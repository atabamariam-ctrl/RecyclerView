package com.example.recyclerview;

import android.os.CpuHeadroomParams;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder>
{
    private String[] mDataset ;
    public  static  class MyViewHolder extends  RecyclerView.ViewHolder {
        public TextView textView ;
        public MyViewHolder (View v ) {
            super(v);
            textView= v .findViewById(R.id.tvFirstNameRow) ;

        }
    }
    // Provide a suitable constructor (depends on the kind of dataset )
    public MyAdapter(String[] myDataset ) { mDataset = myDataset; }

    // Create new views ( invoked by the layout manager )
    @Override
    public MyAdapter.MyViewHolder onCreateViewHolder (ViewGroup parent ,
                                                      int viewType ) {
        // create a new view
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.data_row , parent , false) ;

        return new MyViewHolder(v) ;

    }
    //Replace the contents of a view (invoked by the layout manager )
    @Override
    public void onBindViewHolder (MyViewHolder holder , int position ) {
        // - get element from your dataset at this position
        // - replace the contents of the view with that element
        holder.textView.setText(mDataset[position]);
    }

    @Override
    public int getItemCount() {
        return mDataset.length;
    }
}
