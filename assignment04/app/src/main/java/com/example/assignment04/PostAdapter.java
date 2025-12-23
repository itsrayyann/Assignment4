package com.example.assignment04;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    // Final list ensures the reference never changes, preventing NullPointerExceptions
    private final List<Post> postList = new ArrayList<>();
    private final OnItemClickListener listener;

    // Interface for handling click and long-click (Requirement 5.4 & 6.3)
    public interface OnItemClickListener {
        void onItemClick(Post post);
        void onItemLongClick(View view, Post post);
    }

    public PostAdapter(List<Post> initialPosts, OnItemClickListener listener) {
        if (initialPosts != null) {
            this.postList.addAll(initialPosts);
        }
        this.listener = listener;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Using built-in simple_list_item_2 which contains two TextViews
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post post = postList.get(position);
        holder.title.setText(post.getTitle());
        holder.body.setText(post.getBody());

        // Standard Click (Requirement 7: Open WebView)
        holder.itemView.setOnClickListener(v -> listener.onItemClick(post));

        // Long Click (Requirement 6.3: Show Popup Menu)
        holder.itemView.setOnLongClickListener(v -> {
            listener.onItemLongClick(v, post);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return postList.size();
    }

    /**
     * Efficiently updates the list using DiffUtil (Requirement 5.3)
     */
    public void updateData(List<Post> newList) {
        // Calculate differences between old and new list
        PostDiffCallback diffCallback = new PostDiffCallback(this.postList, newList);
        DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(diffCallback);

        // Update internal data without changing the final list reference
        this.postList.clear();
        if (newList != null) {
            this.postList.addAll(newList);
        }

        // Notify RecyclerView of specific changes (insertions, removals, etc.)
        diffResult.dispatchUpdatesTo(this);
    }

    /**
     * Public static class to fix "visibility scope" error.
     */
    public static class PostViewHolder extends RecyclerView.ViewHolder {
        TextView title, body;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            // text1 and text2 are the standard IDs for simple_list_item_2
            title = itemView.findViewById(android.R.id.text1);
            body = itemView.findViewById(android.R.id.text2);
        }
    }

    /**
     * Helper class for DiffUtil to compare items
     */
    private static class PostDiffCallback extends DiffUtil.Callback {
        private final List<Post> oldList;
        private final List<Post> newList;

        public PostDiffCallback(List<Post> oldList, List<Post> newList) {
            this.oldList = oldList;
            this.newList = newList;
        }

        @Override
        public int getOldListSize() { return oldList.size(); }
        @Override
        public int getNewListSize() { return newList != null ? newList.size() : 0; }

        @Override
        public boolean areItemsTheSame(int oldPos, int newPos) {
            return oldList.get(oldPos).getId() == newList.get(newPos).getId();
        }

        @Override
        public boolean areContentsTheSame(int oldPos, int newPos) {
            Post oldPost = oldList.get(oldPos);
            Post newPost = newList.get(newPos);
            return oldPost.getTitle().equals(newPost.getTitle()) &&
                    oldPost.getBody().equals(newPost.getBody());
        }
    }
}