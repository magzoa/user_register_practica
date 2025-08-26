package py.edu.facitec.magzoa.userregisterpractica;

import android.content.Context;

public class UserDao extends DBA<User>{


    public UserDao(Context context){

        init(context,User.class);

    }
}
