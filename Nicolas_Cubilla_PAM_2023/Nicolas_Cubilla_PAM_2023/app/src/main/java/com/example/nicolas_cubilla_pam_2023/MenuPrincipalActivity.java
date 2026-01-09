package com.example.nicolas_cubilla_pam_2023;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Menu;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.navigation.NavigationView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.view.GravityCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

// SE AGREGA LA PARTE --NavigationView.OnNavigationItemSelectedListener
public class MenuPrincipalActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener
{
    private AppBarConfiguration mAppBarConfiguration;

    private EditText aux_conectado;

    //PDFView testpdf ;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {

        //coincide
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_principal);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ///usuario logeado recibe parametro del acceso
        //aux_conectado = (EditText) findViewById(R.id.txtusuconectado);
        //Bundle bundle = this.getIntent().getExtras();
        //if(bundle != null)
        //{
          //  aux_conectado.setText(bundle.getString("parametro_usu"));
       // }
        ///

        ///***SE AGREGA
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        ///***

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp()
    {
        //NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
        NavController navController = Navigation.findNavController(this, R.id.nav_view);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    //**SE AGREGA
    @Override
    public boolean onOptionsItemSelected(MenuItem item)
    {
        int id = item.getItemId();
        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings)
        {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    //**

    //**SE AGREGA
    @SuppressWarnings("StatementWithEmptyBody")
    //@Override
    public boolean onNavigationItemSelected(MenuItem item)
    {
        int id = item.getItemId();


        //String var_codigo = bundle.getString("parametro_usu");

        if (id == R.id.nav_caja)
        {
            Intent siguiente = new Intent(this, cajaActivity.class);

            //Intent siguiente = new Intent(this, QrlectorActivity.class);
            startActivity(siguiente);

        }

        if (id == R.id.nav_usuario)
        {
            Bundle bundle = this.getIntent().getExtras();
            if (bundle.getString("parametro_rol").equals("ADMINISTRADOR"))
            {
                ///control del estado
                Intent siguiente = new Intent(this, UsuarioActivity.class);
                startActivity(siguiente);

            }
            else // no tiene permisos
            {
                Toast.makeText(this, "No tiene Privilegios para utlizar esta Opcion..", Toast.LENGTH_LONG).show();
            }
        }


        if (id == R.id.nav_salir)
        {
            //
            finish();
        }

        //llamar el ectivity del manual
        if (id == R.id.nav_pais)
        {
            Intent siguiente = new Intent(this, paisActivity.class);
            startActivity(siguiente);
        }
        if (id == R.id.nav_sucursal)
        {
            Intent siguiente = new Intent(this, SucursalActivity.class);
            startActivity(siguiente);
        }


        //llamar el ectivity del presupuesto
        if (id == R.id.nav_ciudad)
        {
            Intent siguiente = new Intent(this, ciudadActivity.class);
            startActivity(siguiente);
        }
        //llamar el activity al apertura-cierre
        if (id == R.id.nav_aperturacierre)
        {
            Intent siguiente = new Intent(this, AperturacierreActivity.class);
            startActivity(siguiente);
        }
        ///llamar al arqueo
        if (id == R.id.nav_arqueo)
        {
            Intent siguiente = new Intent(this, ArqueoActivity.class);
            startActivity(siguiente);
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
    //***
}