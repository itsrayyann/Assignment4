package com.example.assignment04;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private PostAdapter adapter;
    private DatabaseHelper dbHelper;
    private SharedPreferences prefs;
    private Post selectedPost; // Track which item was long-pressed for Context/Popup menus

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);

        // SECTION 1: Theme Logic (Must be called BEFORE super.onCreate)
        if (prefs.getBoolean("dark_mode", false)) {
            setTheme(androidx.appcompat.R.style.Theme_AppCompat_DayNight);
        } else {
            setTheme(androidx.appcompat.R.style.Theme_AppCompat_Light);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Database and UI components
        dbHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // SECTION 6.2: Register for Context Menu
        registerForContextMenu(recyclerView);

        // SECTION 5: Adapter Implementation
        adapter = new PostAdapter(new ArrayList<>(), new PostAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Post post) {
                // SECTION 7: WebView Navigation
                Intent intent = new Intent(MainActivity.this, WebViewActivity.class);
                intent.putExtra("url", "https://dummyjson.com/posts/" + post.getId());
                startActivity(intent);
            }

            @Override
            public void onItemLongClick(View view, Post post) {
                // Store reference for menu actions
                selectedPost = post;
                // SECTION 6.3: Popup Menu
                showPopupMenu(view, post);
            }
        });
        recyclerView.setAdapter(adapter);

        // SECTION 9: Activity Lifecycle Handling
        if (savedInstanceState != null) {
            updateList(); // Load from local DB on rotation
        } else {
            fetchData(); // Fresh fetch on first launch
        }
    }

    private void fetchData() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://dummyjson.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);

        // SECTION 3: API Integration with correct Callback implementation
        api.getPosts().enqueue(new Callback<PostResponse>() {
            @Override
            public void onResponse(@NonNull Call<PostResponse> call, @NonNull Response<PostResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Post> posts = response.body().getPosts();
                    // SECTION 4: Local Data Persistence (Insert)
                    for (Post p : posts) {
                        dbHelper.insertPost(p);
                    }
                    updateList();
                }
            }

            @Override
            public void onFailure(@NonNull Call<PostResponse> call, @NonNull Throwable t) {
                // Requirement 3.4: Handle network failure (Offline Mode)
                Toast.makeText(MainActivity.this, "Offline Mode: Loading local data", Toast.LENGTH_SHORT).show();
                updateList();
            }
        });
    }

    private void updateList() {
        // SECTION 4.3: Retrieve data from SQLite
        adapter.updateData(dbHelper.getAllPosts());
    }

    // SECTION 6.1: Options Menu Implementation
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Toggle Dark Mode");
        menu.add(0, 2, 1, "Logout");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == 1) {
            boolean current = prefs.getBoolean("dark_mode", false);
            prefs.edit().putBoolean("dark_mode", !current).apply();
            recreate(); // Runtime Theme Switch
            return true;
        } else if (id == 2) {
            // SECTION 2.3: Logout logic
            prefs.edit().putBoolean("isLoggedIn", false).apply();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // SECTION 6.2: Context Menu (Delete functionality)
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Post Options");
        menu.add(0, 101, 0, "Delete Post (SQLite)");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (item.getItemId() == 101 && selectedPost != null) {
            // SECTION 4.4: CRUD Delete
            dbHelper.deletePost(selectedPost.getId());
            updateList();
            Toast.makeText(this, "Post Deleted", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // SECTION 6.3: Popup Menu (Update functionality)
    private void showPopupMenu(View view, Post post) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenu().add("Edit Title Locally");
        popup.setOnMenuItemClickListener(item -> {
            // SECTION 4.4: CRUD Update
            dbHelper.updatePost(post.getId(), "UPDATED: " + post.getTitle());
            updateList();
            return true;
        });
        popup.show();
    }

    // SECTION 9.2: Preserve UI state using onSaveInstanceState
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_data_loaded", true);
    }
}