package com.example.pokedex;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class AdapterPokemon extends RecyclerView.Adapter<AdapterPokemon.ViewHolder> {
    private List<PokemonInfo> lista;
    private Set<String> capturados;
    private Map<String, PokemonInfo> mapa;
    public AdapterPokemon(List<PokemonInfo> lista, Set<String> capturados, Map<String, PokemonInfo> mapa) {
        this.lista = lista;
        this.capturados = capturados;
        this.mapa = mapa;
    }
    @NonNull
    @Override
    public AdapterPokemon.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pokemon,
                parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull AdapterPokemon.ViewHolder holder, int position){
        PokemonInfo p = lista.get(position);
        if(capturados.contains(p.getNome())){
            holder.numero.setText("#"+p.getNumero());
            holder.nome.setText(p.getNome());
        } else {
            holder.numero.setText("#???");
            holder.nome.setText("Desconhecido");
        }
        holder.itemView.setOnClickListener(v -> {
            if(!capturados.contains(p.getNome())){
                return;
            }
            PokemonInfo info = mapa.get(p.getNome());
            new AlertDialog.Builder(v.getContext()).setTitle(info.getNome()).setMessage(
                    "Número: #" +info.getNumero()
                    +"\nTipo: " +info.getTipo()
                    +"\nGeração: "+info.getGeracao()
                    +"\nEncontrado:"+info.getEncontros() + "x"
            ).show();
        });
    }
    @Override
    public int getItemCount(){
        return lista.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView numero;
        TextView nome;
        public ViewHolder(@NonNull View itemView){
            super(itemView);
            numero = itemView.findViewById(R.id.txtNumero);
            nome = itemView.findViewById(R.id.txtNome);
        }
    }
}
