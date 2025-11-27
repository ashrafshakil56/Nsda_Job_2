package com.example.userprofileregistration

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.userprofileregistration.databinding.ActivityAddProfileBinding
import com.example.userprofileregistration.databinding.ActivityProfileListBinding

class AddProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddProfileBinding
    private lateinit var profileViewModel: UserProfileViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        profileViewModel = ViewModelProvider(this).get(UserProfileViewModel::class.java)
        binding.addBtn.setOnClickListener {
            val name = binding.profileNameEt.text.toString()
            val email = binding.profileEmailEt.text.toString()
            val dob = binding.profileDOBEt.text.toString()
            val district = binding.profileDistrictEt.text.toString()
            val mobile = binding.profilemobileEt.text.toString()
            val userProfile = UserProfile(name = name, email = email, dob = dob, district = district, mobile = mobile)
            profileViewModel.insertuserprofile(userProfile)
            finish()
        }
    }
}