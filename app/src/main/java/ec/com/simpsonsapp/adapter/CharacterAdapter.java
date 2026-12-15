package ec.com.simpsonsapp.adapter;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import ec.com.simpsonsapp.R;
import ec.com.simpsonsapp.entity.CharacterEntity;

public class CharacterAdapter extends RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder>{

    Context ctx;
    List<CharacterEntity> lstItems;
    final Set<Integer> expandedPositions = new HashSet<>();

    final String URL_IMAGE_BASE = "https://cdn.thesimpsonsapi.com/200";

    public CharacterAdapter(Context ctx, List<CharacterEntity> characters) {
        this.ctx = ctx;
        this.lstItems = characters;
    }

    @NonNull
    @Override
    public CharacterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.characters_items, parent, false);
        CharacterViewHolder holder = new CharacterViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull CharacterViewHolder holder, int position) {
        CharacterEntity items = lstItems.get(position);
        String urlImagesCharacter = URL_IMAGE_BASE + items.getPortrait_path();
        Picasso.get()
                .load(urlImagesCharacter)
                .into(holder.imgCharacter);
        holder.tvCharacter.setText(items.getName());
        holder.tvOccupation.setText(items.getOccupation());
        if (items.getAge() > 0 ){
            holder.tvAge.setText(String.valueOf(items.getAge()));
            holder.tvAge.setVisibility(View.VISIBLE);
        } else {
            holder.tvAge.setVisibility(View.GONE);
        }
        if (items.getStatus() != null && !items.getStatus().isEmpty()) {
            if (items.getStatus().equalsIgnoreCase("Deceased")) {
                holder.tvStatus.setTextColor(ctx.getResources().getColor(R.color.red));
                holder.tvStatus.setBackground(
                        ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.share_rounded_corner_with_border_red));
            }else {
                holder.tvStatus.setTextColor(ctx.getResources().getColor(R.color.green));
                holder.tvStatus.setBackground(
                        ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.share_rounded_corner_with_border_green));
            }
            holder.tvStatus.setText(items.getStatus());
        }
        holder.tvPhrase.setEllipsize(android.text.TextUtils.TruncateAt.END);
        holder.tvReadMore.setVisibility(View.GONE);
        boolean isExpanded = expandedPositions.contains(position);
        if (items.getPhrases() != null && items.getPhrases().length > 0) {
            holder.tvPhrase.setMaxLines(isExpanded ? Integer.MAX_VALUE : 2);
            holder.tvReadMore.setText(isExpanded ? "Leer menos" : "Leer más");

            // Verificamos una vez dibujado el TextView si el texto supera las 2 líneas
            holder.tvPhrase.post(new Runnable() {
                @Override
                public void run() {
                    Layout layout = holder.tvPhrase.getLayout();
                    if (layout != null) {
                        int lineCount = layout.getLineCount();
                        boolean overflow = lineCount > 2 || (lineCount > 0 && layout.getEllipsisCount(lineCount - 1) > 0);
                        if (overflow || expandedPositions.contains(position)) {
                            holder.tvReadMore.setVisibility(View.VISIBLE);
                        }
                    }
                }
            });

            // Alterna el estado guardado y pide reenlazar este item para que se remida su altura
            holder.tvReadMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int adapterPosition = holder.getBindingAdapterPosition();
                    if (adapterPosition == RecyclerView.NO_POSITION) return;
                    if (expandedPositions.contains(adapterPosition)) {
                        expandedPositions.remove(adapterPosition);
                    } else {
                        expandedPositions.add(adapterPosition);
                    }
                    notifyDataSetChanged();
                }
            });
            holder.tvPhrase.setText(items.getPhrases()[0]);
            holder.tvPhrase.setVisibility(View.VISIBLE);
        } else {
            holder.tvPhrase.setVisibility(View.GONE);
        }

    }

    @Override
    public int getItemCount() {
        return lstItems.size();
    }

    public void addCharacterNew(List<CharacterEntity> lstCharacters) {
        int initialPosition = lstItems.size();
        lstItems.addAll(lstCharacters);
        notifyItemRangeInserted(initialPosition, lstItems.size());
    }

    class CharacterViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCharacter;
        TextView tvCharacter;
        TextView tvOccupation;
        TextView tvAge;
        TextView tvStatus;
        TextView tvPhrase;
        TextView tvReadMore;


        public CharacterViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCharacter = itemView.findViewById(R.id.img_character);
            tvCharacter = itemView.findViewById(R.id.tv_characters);
            tvOccupation = itemView.findViewById(R.id.tv_occupation);
            tvAge = itemView.findViewById(R.id.tv_age);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvPhrase = itemView.findViewById(R.id.tv_phrase);
            tvReadMore = itemView.findViewById(R.id.tv_read_more);
        }
    }
}
