package me.example.sample.sql;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;

public class SQlite extends SQLiteOpenHelper {

        private SQLiteDatabase db;

        public SQlite(Context context) {
            super(context, "data.txt", null, 3);
            db = getReadableDatabase();
        }


        @Override
        public void onCreate(SQLiteDatabase  db) {

            db.execSQL("CREATE TABLE IF NOT EXISTS user(_id INTEGER PRIMARY KEY AUTOINCREMENT, account TEXT, password TEXT, confidentiality TEXT)");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS user");
            db.execSQL("CREATE TABLE IF NOT EXISTS user(_id INTEGER PRIMARY KEY AUTOINCREMENT, account TEXT, password TEXT, confidentiality TEXT)");
//            onCreate(db);
        }
    public void delete(String account,String password,String confidentiality){
        db.execSQL( "DELETE FROM user WHERE account = ? AND password = ? AND confidentiality = ?",new Object[]{account,password,confidentiality});
    }

        public void add(String account, String password, String confidentiality) {
            db.execSQL("INSERT INTO user(account,password,confidentiality)VALUES(?,?,?)",new Object[]{account,password,confidentiality});
        }

        public ArrayList<User> getAllDATA() {
            ArrayList<User> list = new ArrayList<User>();
//            Cursor cursor = db.query("user",null,null,null,null,null,"name DESC");
            Cursor cursor = db.query("user",null,null,null,null,null,null);
            while(cursor.moveToNext()){
//                String name = cursor.getString(cursor.getColumnIndex("name"));
                String account = cursor.getString(1);
//                String password = cursor.getString(cursor.getColumnIndex("password"));
                String password = cursor.getString(2);
                String confidentiality = cursor.getString(3);
                Log.d("sty",account+":"+password);
                list.add(new User(account,password,confidentiality));
            }
            return list;
        }
    public ArrayList<User> confidentiality() {
        ArrayList<User> list = new ArrayList<User>();
//            Cursor cursor = db.query("user",null,null,null,null,null,"name DESC");
        Cursor cursor = db.query("user",null,null,null,null,null,null);
        while(cursor.moveToNext()){
//                String name = cursor.getString(cursor.getColumnIndex("name"));
            String account = cursor.getString(1);
//                String password = cursor.getString(cursor.getColumnIndex("password"));
            String password = cursor.getString(2);
            String confidentiality = cursor.getString(3);
            Log.d("sty",account+":"+password+":"+confidentiality);
            list.add(new User(account,password,confidentiality));
        }
        return list;
    }
    public void updata(String account,String confidentiality,String password) {
        db.execSQL("UPDATE user SET password =? ", new Object[]{password});
    }
    }




