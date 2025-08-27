package py.edu.facitec.magzoa.userregisterpractica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    UserDao userDao;

    ListView userListView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        userListView =findViewById(R.id.userListView);
        userDao=new UserDao(this);
        //cargarDatos();

    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }

    private void cargarDatos() {

        List<User> users=userDao.obtenerTodos();
        ArrayAdapter adapter=new ArrayAdapter(this, android.R.layout.simple_list_item_1,users);
        userListView.setAdapter(adapter);






    }

    public void registerUser(View view) {

        Intent intent =new Intent(this,RegisterActivity.class);
        startActivity(intent);


    }
}