package com.pmob.Post5_409

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.pmob.Post5_409.databinding.ItemPostBinding

class PostAdapter(
    private val onMenuClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    // Declare postList as a property of the class
    private var postList: List<Post> = emptyList()

    inner class PostViewHolder(private val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(post: Post) {
            binding.apply {
                tvPostUsername.text = post.username
                tvCaption.text = post.caption

                ivPostAvatar.load(post.avatarUri) {
                    crossfade(true)
                    placeholder(R.drawable.ic_launcher_foreground)
                    error(R.drawable.ic_launcher_foreground)
                }
                ivPostImage.load(post.imageUri) {
                    crossfade(true)
                    placeholder(R.drawable.ic_launcher_background)
                }

                ivMore.setOnClickListener {
                    onMenuClick(post)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PostViewHolder(binding)
    }

    override fun getItemCount(): Int = postList.size

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(postList[position])
    }

    fun submitList(posts: List<Post>) {
        postList = posts
        notifyDataSetChanged() // This is fine for basic cases, but see the recommendation below.
    }
}
