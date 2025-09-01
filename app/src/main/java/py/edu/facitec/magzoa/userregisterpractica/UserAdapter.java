package py.edu.facitec.magzoa.userregisterpractica;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class UserAdapter extends BaseAdapter {

   List<User> users;

   Context context;

    public UserAdapter(List<User> users, Context context) {
        this.users = users;
        this.context = context;
    }

    @Override
    public int getCount() {
        return this.users.size();
    }

    @Override
    public Object getItem(int position) {
        return this.users.get(position);
    }

    @Override
    public long getItemId(int position) {
        return this.users.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

     View view =convertView;

     if(view==null){
         view = LayoutInflater.from(context).inflate(R.layout.item_user,null);
     }

       User user=this.users.get(position);

        TextView nameTextView=view.findViewById(R.id.textViewName);

        TextView emailTextView=view.findViewById(R.id.textViewEmail);


        nameTextView.setText(user.getName());
        emailTextView.setText(user.getEmail());

        return view;
    }
}
