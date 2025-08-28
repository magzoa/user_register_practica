package py.edu.facitec.magzoa.userregisterpractica;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    EditText nameEditText;
    EditText emailEditText;
    EditText passwordEditText;
    EditText repeatPasswordEditText;
UserDao userDao;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        nameEditText=findViewById(R.id.userName);
        emailEditText=findViewById(R.id.userEmail);
        passwordEditText=findViewById(R.id.userPassword);
        repeatPasswordEditText=findViewById(R.id.userPasswordRepeat);


        userDao=new UserDao(this);

    }

    public void saveUser(View view) {

        User user=new User();

        user.setName(nameEditText.getText().toString());
        user.setEmail(emailEditText.getText().toString());
        user.setPassword(passwordEditText.getText().toString());


        if(user.getName().isEmpty()){
            nameEditText.setError(getString(R.string.error_name));
        return;
        }
//android.util;
        if(!Patterns.EMAIL_ADDRESS.matcher(user.getEmail()).matches()){
        emailEditText.setError(getString(R.string.input_email_address_not_is_valid));
        return;
        }

        if(!user.getPassword().equals(repeatPasswordEditText.getText().toString())){

            passwordEditText.setError(getString(R.string.the_password_does_not_match));
            repeatPasswordEditText.setError(getString(R.string.the_password_does_not_match));
            return;
        }

        if(user.getPassword().isEmpty()){
            passwordEditText.setError(getString(R.string.password_is_empty_please_complete));
         return;
        }


        userDao.guardar(user);
        nameEditText.setText(null);
        emailEditText.setText(null);
        passwordEditText.setText(null);
        repeatPasswordEditText.setText(null);

        Toast.makeText(this, R.string.user_save, Toast.LENGTH_SHORT).show();
        finish();



    }
}