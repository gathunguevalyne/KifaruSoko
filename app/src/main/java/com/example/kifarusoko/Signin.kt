package com.example.kifarusoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find the 3 views
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signin= findViewById<Button>(R.id.signin)


//        set onclicklistener
        signin.setOnClickListener {
//            specify API
            val api="https://evalynekifaru.alwaysdata.net/api/signin"
//            get the data to post
            val data= RequestParams()
            data.put("email",email.text.toString().trim())
            data.put("password",password.text.toString().trim())

//            define api helper
            val helper= ApiHelper(applicationContext)

//            post data using post login function
            helper.post_login(api,data)
//            the api helper takes the data and posts to API
        }
    }
}