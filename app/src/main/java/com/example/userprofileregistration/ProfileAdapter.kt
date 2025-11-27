package com.example.userprofileregistration

import android.provider.ContactsContract
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ProfileAdapter: ListAdapter<UserProfile, ProfileAdapter.ProfileViewHolder>(DiffCallBack()) {

    private var onItemClickListener: ((UserProfile) -> Unit)? = null
    private var onDeleteClickListener: ((UserProfile) -> Unit)? = null
    private var onUpdateClickListener: ((UserProfile) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.profile_item_layout, parent, false)
        return ProfileViewHolder(itemView)
    }
    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val currentItem = getItem(position)
        holder.bind(currentItem)
    }
    fun setOnItemClickListener(listener: (UserProfile) -> Unit) {
        onItemClickListener = listener
    }
   fun setOnDeleteClickListener(listener: (UserProfile) -> Unit) {
        onDeleteClickListener = listener
    }
    fun setOnUpdateClickListener(listener: (UserProfile) -> Unit) {
        onUpdateClickListener = listener
    }




    inner class ProfileViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
    private val profileName: TextView = itemView.findViewById(R.id.userNameTxt)
    private val profileEmail: TextView = itemView.findViewById(R.id.userEmailTxt)
    private val profileDOB: TextView = itemView.findViewById(R.id.userDOBTxt)
    private val profileDistrict: TextView = itemView.findViewById(R.id.userDistritTxt)
    private val profileMobile: TextView = itemView.findViewById(R.id.userMobileTxt)

        private val deleteBtn: ImageButton = itemView.findViewById(R.id.deleteBtn)
        private val updateBtn: ImageButton = itemView.findViewById(R.id.updateBtn)

    init {
        itemView .setOnClickListener {
            val position = adapterPosition
            if (position != RecyclerView.NO_POSITION) {
                val profile = getItem(position)
                onItemClickListener?.invoke(profile)
            }
        }
            deleteBtn.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val profile = getItem(position)
                    onDeleteClickListener?.invoke(profile)
                }
        }
        updateBtn.setOnClickListener {
            val position = adapterPosition
            if (position != RecyclerView.NO_POSITION) {
                val profile = getItem(position)
                onUpdateClickListener?.invoke(profile)
            }
        }
    }
        fun bind(userProfile: UserProfile) {
            profileName.text = userProfile.name
            profileEmail.text = userProfile.email
            profileDOB.text = userProfile.dob
            profileDistrict.text = userProfile.district
            profileMobile.text = userProfile.mobile
        }

    }

class DiffCallBack : DiffUtil.ItemCallback<UserProfile>() {
    override fun areItemsTheSame(oldItem: UserProfile, newItem: UserProfile): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: UserProfile, newItem: UserProfile): Boolean {
        return oldItem == newItem
    }
}
}