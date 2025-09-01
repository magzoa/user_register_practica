package py.edu.facitec.magzoa.userregisterpractica;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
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

        userListView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                User user=(User) parent.getAdapter().getItem(position);

             eliminarUsuario(user);
             
                return false;
            }


        });

    }

    private void eliminarUsuario(User user) {
//compat
      new  AlertDialog.Builder(this).setTitle(R.string.confirm_delete_user)
              .setMessage(user.getName())
              .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                  @Override
                  public void onClick(DialogInterface dialog, int which) {

               userDao.delete(user.getId());

               cargarDatos();
                  }
              }).setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                  @Override
                  public void onClick(DialogInterface dialog, int which) {
                      dialog.dismiss();
                  }
              }).show();

    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }

    private void cargarDatos() {

        List<User> users=userDao.obtenerTodos();
        //ArrayAdapter adapter=new ArrayAdapter(this, android.R.layout.simple_list_item_1,users);
            //Uso del adaptador personalizado.
        UserAdapter adapter=new UserAdapter(users,this);


        userListView.setAdapter(adapter);






    }

    public void registerUser(View view) {

        Intent intent =new Intent(this,RegisterActivity.class);
        startActivity(intent);


    }
}