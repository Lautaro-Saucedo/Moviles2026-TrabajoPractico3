package com.example.trabajopractico;

import android.app.Application;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopractico.Libro.Libro;

import java.util.List;

public class DetalleActivityViewModel extends AndroidViewModel {
    private List<Libro> lista;
    private MutableLiveData<Libro> libro;
    public DetalleActivityViewModel(@NonNull Application application) {
        super(application);
        iniciarLista();
    }

    public LiveData<Libro> getLibro(){
        if(libro == null){
            libro = new MutableLiveData<>();
        }
        return libro;
    }

    public void iniciarLista(){
        List<Libro> l = List.of(
            new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "La historia de la familia Buendía a lo largo de varias generaciones en el pueblo ficticio de Macondo, donde lo mágico y lo real se entrelazan.", 417, R.drawable.img1),
            new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Las aventuras de un hidalgo que, influenciado por libros de caballería, decide convertirse en caballero andante junto a su fiel escudero Sancho Panza.", 863, R.drawable.img2),
            new Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001, "Un joven descubre un libro maldito en la Barcelona de posguerra y se ve envuelto en un misterio literario lleno de secretos y peligro.", 565, R.drawable.img3),
            new Libro("El principito", "Antoine de Saint-Exupéry", 1943, "Un pequeño príncipe viaja de planeta en planeta, aprendiendo sobre la vida, el amor y la naturaleza humana.", 96, R.drawable.img4),
            new Libro("1984", "George Orwell", 1949, "Una distopía donde un régimen totalitario controla cada aspecto de la vida y la libertad individual es prácticamente inexistente.", 328, R.drawable.img5),
            new Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", 1981, "La reconstrucción de un asesinato anunciado, donde todo un pueblo conoce el crimen pero nadie logra evitarlo.", 120, R.drawable.img6),
            new Libro("Rayuela", "Julio Cortázar", 1963, "Una novela experimental que permite múltiples formas de lectura, explorando la vida, el amor y la búsqueda existencial.", 736, R.drawable.img7),
            new Libro("El nombre de la rosa", "Umberto Eco", 1980, "Un monje investiga una serie de misteriosos asesinatos en una abadía medieval llena de secretos y simbolismo.", 512, R.drawable.img8),
            new Libro("Fahrenheit 451", "Ray Bradbury", 1953, "En una sociedad donde los libros están prohibidos, los bomberos se encargan de quemarlos para mantener el control social.", 249, R.drawable.img9),
            new Libro("Orgullo y prejuicio", "Jane Austen", 1813, "La historia de Elizabeth Bennet y su relación con el enigmático señor Darcy, explorando las normas sociales y el amor.", 432, R.drawable.img10)
        );
        lista = l;
    }

    public void buscarLibro(String titulo){
        Libro l = lista.stream().filter(
            (libro)-> libro.getTitulo().equalsIgnoreCase(titulo))
            .findFirst().orElse(null);
        if(l == null){
            Toast.makeText(getApplication().getApplicationContext(),"Libro no encontrado.",Toast.LENGTH_LONG).show();
        } else {
            libro.setValue(l);
        }
    }
}
