package com.example.ejemplolistview;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.ejemplolistview.modelo.Inmueble;

import java.util.ArrayList;
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {
private MutableLiveData<List<Inmueble>> inmuebleMutable;
    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Inmueble>> getInmuebleMutable(){
        if(inmuebleMutable==null){
            inmuebleMutable=new MutableLiveData<>();
        }
        return inmuebleMutable;
    }
    public void leerInmuebles(){
        ArrayList<Inmueble> inmuebles = new ArrayList<>();
        inmuebles.add(new Inmueble("colon 321", 200, 15000, R.drawable.casa1));
        inmuebles.add(new Inmueble("mitre 724", 120, 7000, R.drawable.casa2));
        inmuebles.add(new Inmueble("independencia 24", 200, 20000, R.drawable.casa3));
        inmuebleMutable.setValue(inmuebles);
    }
}
