package ec.com.simpsonsapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import ec.com.simpsonsapp.R;
import ec.com.simpsonsapp.model.SimpsonEpisode;

public class EpisodeAdapter extends RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder> {

    private List<SimpsonEpisode> episodeList = new ArrayList<>();

    public void setEpisodes(List<SimpsonEpisode> episodes) {
        this.episodeList = episodes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EpisodeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simpson_episode, parent, false);
        return new EpisodeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EpisodeViewHolder holder, int position) {
        SimpsonEpisode episode = episodeList.get(position);
        holder.tvEpisodeTitle.setText(episode.getTitle());
        holder.tvEpisodeSeason.setText(holder.itemView.getContext().getString(
                R.string.season_episode_format, episode.getSeason(), episode.getEpisodeNumber()));
        holder.tvSynopsis.setText(episode.getSynopsis());

        Glide.with(holder.itemView.getContext())
                .load(episode.getImage())
                .placeholder(R.drawable.ic_cat_episodes)
                .error(R.drawable.ic_cat_episodes)
                .into(holder.imgEpisode);
    }

    @Override
    public int getItemCount() {
        return episodeList != null ? episodeList.size() : 0;
    }

    static class EpisodeViewHolder extends RecyclerView.ViewHolder {
        ImageView imgEpisode;
        TextView tvEpisodeTitle;
        TextView tvEpisodeSeason;
        TextView tvSynopsis;

        public EpisodeViewHolder(@NonNull View itemView) {
            super(itemView);
            imgEpisode = itemView.findViewById(R.id.imgEpisode);
            tvEpisodeTitle = itemView.findViewById(R.id.tvEpisodeTitle);
            tvEpisodeSeason = itemView.findViewById(R.id.tvEpisodeSeason);
            tvSynopsis = itemView.findViewById(R.id.tvSynopsis);
        }
    }
}