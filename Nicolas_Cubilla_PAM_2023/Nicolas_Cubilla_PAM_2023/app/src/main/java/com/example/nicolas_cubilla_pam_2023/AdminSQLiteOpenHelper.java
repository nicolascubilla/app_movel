package com.example.nicolas_cubilla_pam_2023;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AdminSQLiteOpenHelper extends SQLiteOpenHelper
{
    public AdminSQLiteOpenHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version)
   {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase bd_pam3)
    {
        //SQLITE BASE DE DATOS NATIVA
        bd_pam3.execSQL("create table apertura_cierre(id_apecie integer primary key autoincrement, id_caja integer, cod_usu integer, cod_suc integer, ape_fecha date, ape_monto integer, cie_fecha date, cie_monto integer, cie_montodif integer, apecie_estado text)");
        bd_pam3.execSQL("create table pais(id_pais integer primary key autoincrement, pais_descri text)");
        bd_pam3.execSQL("create table caja(caja_cod integer primary key autoincrement, caja_descri text, caja_estado)");
        bd_pam3.execSQL("create table usuario(cod_usu integer primary key autoincrement, usu_nombre text, usu_rol text, usu_estado text, usu_login integer, usu_clave text)");

        bd_pam3.execSQL("insert into usuario values('01', 'Nicolas cubilla', 'ADMINISTRADOR','ACTIVO', 'admin',123)");
        bd_pam3.execSQL("insert into usuario values('04', 'Nico cubilla', 'ADMINISTRADOR','ACTIVO', 'adin',231)");
        bd_pam3.execSQL("insert into pais values('1','PARAGUAY')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int il)
    {

    }
}
