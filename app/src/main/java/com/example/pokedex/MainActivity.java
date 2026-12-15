package com.example.pokedex;

import android.database.SQLException;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class MainActivity extends AppCompatActivity {
    private Spinner spinner;
    private RecyclerView recyclerView;
    private List<PokemonInfo> lista;
    private Set<String> capturados;
    private Map<String, PokemonInfo> mapa;
    private AdapterPokemon adapter;
    private PokemonDao dao;
    Random random = new Random();
    String[] geracoes = {"Kanto", "Johto", "Hoenn"};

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
        spinner = findViewById(R.id.spinnerGeracao);
        recyclerView = findViewById(R.id.recycler);
        capturados = new HashSet<>();
        mapa = new HashMap<>();
        lista = gerarCatalogo();
        dao = new PokemonDao(this);
        carregarSalvos();
        adapter = new AdapterPokemon(lista,capturados, mapa);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setAdapter(adapter);
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, geracoes));
    }
    private List<PokemonInfo> gerarCatalogo(){
        ArrayList<PokemonInfo> pokemons = new ArrayList<>();
        //Kanto
        pokemons.add(new PokemonInfo(1, "Bulbasaur", "Planta/Veneno", "Kanto"));
        pokemons.add(new PokemonInfo(2, "Ivysaur", "Planta/Veneno", "Kanto"));
        pokemons.add(new PokemonInfo(3, "Venusaur", "Planta/Veneno", "Kanto"));
        pokemons.add(new PokemonInfo(4, "Charmander", "Fogo", "Kanto"));
        pokemons.add(new PokemonInfo(5, "Charmeleon", "Fogo", "Kanto"));
        pokemons.add(new PokemonInfo(6, "Charizard", "Fogo/Voador", "Kanto"));
        pokemons.add(new PokemonInfo(7, "Squirtle", "Água", "Kanto"));
        pokemons.add(new PokemonInfo(8, "Wartortle", "Água", "Kanto"));
        pokemons.add(new PokemonInfo(9, "Blastoise", "Água", "Kanto"));
        //Johto
        pokemons.add(new PokemonInfo(152, "Chikorita", "Planta", "Johto"));
        pokemons.add(new PokemonInfo(153, "Bayleef", "Planta", "Johto"));
        pokemons.add(new PokemonInfo(154, "Meganium", "Planta", "Johto"));
        pokemons.add(new PokemonInfo(155, "Cyndaquil", "Fogo", "Johto"));
        pokemons.add(new PokemonInfo(156, "Quilava", "Fogo", "Johto"));
        pokemons.add(new PokemonInfo(157, "Typhlosion", "Fogo", "Johto"));
        pokemons.add(new PokemonInfo(158, "Totodile", "Água", "Johto"));
        pokemons.add(new PokemonInfo(159, "Croconaw", "Água", "Johto"));
        pokemons.add(new PokemonInfo(160, "Feraligator", "Água", "Johto"));
        //Hoenn
        pokemons.add(new PokemonInfo(252, "Treecko", "Planta", "Hoenn"));
        pokemons.add(new PokemonInfo(253, "Grovyle", "Planta", "Hoenn"));
        pokemons.add(new PokemonInfo(254, "Sceptile", "Planta", "Hoenn"));
        pokemons.add(new PokemonInfo(255, "Torchic", "Fogo", "Hoenn"));
        pokemons.add(new PokemonInfo(256, "Combusken", "Fogo/Lutador", "Hoenn"));
        pokemons.add(new PokemonInfo(257, "Blaziken", "Fogo/Lutador", "Hoenn"));
        pokemons.add(new PokemonInfo(258, "Mudkip", "Água", "Hoenn"));
        pokemons.add(new PokemonInfo(259, "Marshtomp", "Água/Terra", "Hoenn"));
        pokemons.add(new PokemonInfo(260, "Swampert", "Água/Terra", "Hoenn"));
        for(PokemonInfo p: pokemons){
            mapa.put(p.getNome(), p);
        }
        return pokemons;
    }

    // Recupera do banco o que já foi capturado
    private void carregarSalvos(){
        for(PokemonInfo salvo: dao.listar()){
            PokemonInfo p = mapa.get(salvo.getNome());
            if(p != null){
                capturados.add(p.getNome());
                p.setEncontros(salvo.getEncontros());
            }
        }
    }

    public void explorar(View v){
        String geracao = spinner.getSelectedItem().toString();
        ArrayList<PokemonInfo> pool = new ArrayList<>();
        for (PokemonInfo p: lista){
            if(p.getGeracao().equals(geracao)){
                pool.add(p);
            }
        }
        PokemonInfo sorteado = pool.get(random.nextInt(pool.size()));
        capturados.add(sorteado.getNome());
        sorteado.registrarEncontro();
        try {
            dao.adicionar(sorteado);
        } catch (SQLException e) {
            Toast.makeText(this, "Não foi possível salvar", Toast.LENGTH_SHORT).show();
        }
        Toast.makeText(this, "Encontrou "+ sorteado.getNome(), Toast.LENGTH_SHORT).show();
        adapter.notifyDataSetChanged();
    }
    public void resetar(View v){
        dao.limpar();
        capturados.clear();
        for(PokemonInfo p: lista){
            p.setEncontros(0);
        }
        adapter.notifyDataSetChanged();
    }
}