package ec.com.simpsonsapp.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import ec.com.simpsonsapp.DetailsActivity;
import ec.com.simpsonsapp.R;
import ec.com.simpsonsapp.model.SimpsonCharacter;

public class SimpsonAdapter extends RecyclerView.Adapter<SimpsonAdapter.SimpsonViewHolder> {

    private List<SimpsonCharacter> characterList = new ArrayList<>();

    public void setCharacters(List<SimpsonCharacter> characters) {
        this.characterList = characters;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SimpsonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simpson_character, parent, false);
        return new SimpsonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SimpsonViewHolder holder, int position) {
        SimpsonCharacter character = characterList.get(position);
        holder.tvCharacterName.setText(character.getCharacter());
        holder.tvQuote.setText(holder.itemView.getContext().getString(R.string.quote_format, character.getQuote()));

        Glide.with(holder.itemView.getContext())
                .load(character.getImage())
                .placeholder(R.drawable.ic_hamburger)
                .error(R.drawable.ic_hamburger)
                .into(holder.imgCharacter);

        // Click listener on the main LinearLayout container
        LinearLayout llContainer = holder.itemView.findViewById(R.id.ll_item_container);
        llContainer.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), DetailsActivity.class);
            intent.putExtra("PERSONAJE", character);
            holder.itemView.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return characterList != null ? characterList.size() : 0;
    }

    static class SimpsonViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCharacter;
        TextView tvCharacterName;
        TextView tvQuote;

        public SimpsonViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCharacter = itemView.findViewById(R.id.imgCharacter);
            tvCharacterName = itemView.findViewById(R.id.tvCharacterName);
            tvQuote = itemView.findViewById(R.id.tvQuote);
        }
    }
}