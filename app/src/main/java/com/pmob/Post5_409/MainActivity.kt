package com.pmob.Post5_409

import android.app.AlertDialog
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.pmob.Post5_409.databinding.ActivityMainBinding
import com.pmob.Post5_409.databinding.DialogAddPostBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val postViewModel: PostViewModel by viewModels()
    private lateinit var postAdapter: PostAdapter

    private var selectedImageUri: Uri? = null
    private var dialogImageView: ImageView? = null
    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                selectedImageUri = uri
                dialogImageView?.setImageURI(uri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        postViewModel.allPosts.observe(this) { posts ->
            posts?.let {
                postAdapter.submitList(it)
            }
        }

        binding.fabAdd.setOnClickListener {
            showAddOrEditPostDialog(null)
        }
    }

    private fun setupRecyclerView() {
        postAdapter = PostAdapter { post ->
            showPostMenu(post)
        }
        binding.rvPosts.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = postAdapter
        }
    }

    private fun showPostMenu(post: Post) {
        val anchorView = findViewById<ImageView>(post.id) ?: binding.fabAdd
        val popup = PopupMenu(this, anchorView)
        popup.menuInflater.inflate(R.menu.post_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.menu_edit -> {
                    showAddOrEditPostDialog(post)
                    true
                }
                R.id.menu_delete -> {
                    postViewModel.delete(post)
                    Toast.makeText(this, "Post ${post.username} telah dihapus", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun showAddOrEditPostDialog(post: Post?) {
        val dialogBinding = DialogAddPostBinding.inflate(layoutInflater)
        val dialogBuilder = AlertDialog.Builder(this)
            .setView(dialogBinding.root)

        val isEditMode = post != null
        dialogImageView = dialogBinding.ivPreview

        val dialog = dialogBuilder.create()

        if (isEditMode) {
            dialogBinding.tvDialogTitle.text = "Edit Post"
            dialogBinding.etUsername.setText(post?.username)
            dialogBinding.etCaption.setText(post?.caption)
            post?.imageUri?.let {
                dialogBinding.ivPreview.setImageURI(Uri.parse(it))
            }
        } else {
            dialogBinding.tvDialogTitle.text = "Tambah Post Baru"
        }

        dialogBinding.btnTambahGambar.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        dialogBinding.btnSimpan.setOnClickListener {
            val username = dialogBinding.etUsername.text.toString().trim()
            val caption = dialogBinding.etCaption.text.toString().trim()

            if (username.isEmpty() || caption.isEmpty()) {
                Toast.makeText(this, "Isi semua field dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedImageUri == null && !isEditMode) {
                Toast.makeText(this, "Pilih gambar dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dummyAvatarUri = Uri.parse("android.resource://$packageName/${R.drawable.ic_launcher_foreground}").toString()

            if (isEditMode) {
                val updatedPost = post!!.copy(
                    username = username,
                    caption = caption,
                    imageUri = selectedImageUri?.toString() ?: post.imageUri
                )
                postViewModel.update(updatedPost)
                Toast.makeText(this, "Post diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                val newPost = Post(
                    username = username,
                    caption = caption,
                    imageUri = selectedImageUri.toString(),
                    avatarUri = dummyAvatarUri
                )
                postViewModel.insert(newPost)
                Toast.makeText(this, "Post ditambahkan", Toast.LENGTH_SHORT).show()
            }

            selectedImageUri = null
            dialogImageView = null
            dialog.dismiss()
        }

        dialog.show()
    }

}
