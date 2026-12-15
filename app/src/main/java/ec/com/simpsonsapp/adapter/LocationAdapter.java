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
import ec.com.simpsonsapp.model.SimpsonLocation;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.LocationViewHolder> {

    private List<SimpsonLocation> locationList = new ArrayList<>();

    public void setLocations(List<SimpsonLocation> locations) {
        this.locationList = locations;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simpson_location, parent, false);
        return new LocationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        SimpsonLocation location = locationList.get(position);
        holder.tvLocationName.setText(location.getName());
        holder.tvLocationDesc.setText(location.getDescription());

        Glide.with(holder.itemView.getContext())
                .load(location.getImage())
                .placeholder(R.drawable.ic_cat_locations)
                .error(R.drawable.ic_cat_locations)
                .into(holder.imgLocation);
    }

    @Override
    public int getItemCount() {
        return locationList != null ? locationList.size() : 0;
    }

    static class LocationViewHolder extends RecyclerView.ViewHolder {
        ImageView imgLocation;
        TextView tvLocationName;
        TextView tvLocationDesc;

        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            imgLocation = itemView.findViewById(R.id.imgLocation);
            tvLocationName = itemView.findViewById(R.id.tvLocationName);
            tvLocationDesc = itemView.findViewById(R.id.tvLocationDesc);
        }
    }
}