package com.mdAbdulRab.mymehndidesigns;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.ads.nativetemplates.TemplateView;

import java.util.List;

public class ColorMehndiAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<Integer> imageResources;
    private Context context;

    // View Types
    private static final int VIEW_TYPE_ITEM_C = 0;
    private static final int VIEW_TYPE_AD = 1;
    private static final int VIEW_TYPE_ITEM_O = 2;
    private static final int VIEW_TYPE_ITEM_T = 3;
    private static final int VIEW_TYPE_ITEM_F = 4;
    private static final int VIEW_TYPE_ITEM_S = 5;
    private static final int VIEW_TYPE_ITEM_L = 6;
    private static final int VIEW_TYPE_ITEM_FU = 7;
    private static final int VIEW_TYPE_ITEM_W = 8;
    private static final int VIEW_TYPE_ITEM_B = 9;
    private static final int VIEW_TYPE_ITEM_R = 10;


    public ColorMehndiAdapter(Context context, List<Integer> imageResources) {
        this.context = context;
        this.imageResources = imageResources;
    }

    @Override
    public int getItemViewType(int position) {
        if ((position + 1) % 5 == 0) {
            return VIEW_TYPE_AD;
        } else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_C; // Example condition to differentiate item types
        } else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_O;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_T;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_F;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_S;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_L;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_FU;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_W;
        }else if (position % 2 == 0) {
            return VIEW_TYPE_ITEM_B;
        }else {
            return VIEW_TYPE_ITEM_R;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_C) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_C(view);
        } else if (viewType == VIEW_TYPE_ITEM_O) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_O(view);
        } else if (viewType == VIEW_TYPE_ITEM_T) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_T(view);
        } else if (viewType == VIEW_TYPE_ITEM_F) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_F(view);
        } else if (viewType == VIEW_TYPE_ITEM_S) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_S(view);
        } else if (viewType == VIEW_TYPE_ITEM_L) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_L(view);
        } else if (viewType == VIEW_TYPE_ITEM_FU) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_FU(view);
        } else if (viewType == VIEW_TYPE_ITEM_W) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_W(view);
        } else if (viewType == VIEW_TYPE_ITEM_B) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_B(view);
        } else if (viewType == VIEW_TYPE_ITEM_R) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.imagecardview, parent, false);
            return new ItemViewHolder_R(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ads_itemlist, parent, false);
            return new AdViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int imageIndex = position - (position / 5); // Adjusting for inserted ads

        if (holder instanceof ItemViewHolder_C) {
            ItemViewHolder_C itemHolder = (ItemViewHolder_C) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }
        } else if (holder instanceof ItemViewHolder_O) {
            ItemViewHolder_O itemHolder = (ItemViewHolder_O) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_T) {
            ItemViewHolder_T itemHolder = (ItemViewHolder_T) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }
        } else if (holder instanceof ItemViewHolder_F) {
            ItemViewHolder_F itemHolder = (ItemViewHolder_F) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_S) {
            ItemViewHolder_S itemHolder = (ItemViewHolder_S) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_L) {
            ItemViewHolder_L itemHolder = (ItemViewHolder_L) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_FU) {
            ItemViewHolder_FU itemHolder = (ItemViewHolder_FU) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_W) {
            ItemViewHolder_W itemHolder = (ItemViewHolder_W) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_B) {
            ItemViewHolder_B itemHolder = (ItemViewHolder_B) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }

        } else if (holder instanceof ItemViewHolder_R) {
            ItemViewHolder_R itemHolder = (ItemViewHolder_R) holder;
            if (imageIndex < imageResources.size()) {
                int imageRes = imageResources.get(imageIndex);
                itemHolder.itemImage.setImageResource(imageRes);

                itemHolder.itemImage.setOnClickListener(v -> {
                    Intent intent = new Intent(context, DisplayShow.class);
                    intent.putExtra("imageRes", imageRes);
                    context.startActivity(intent);
                });

                itemHolder.itemLove.setOnClickListener(v -> {
                    itemHolder.itemLove.setImageResource(R.drawable.rlove);
                    MyDatabaseHelper dbHelper = new MyDatabaseHelper(context);
                    dbHelper.insertLovedImage(imageRes);
                    Toast.makeText(context, "Image added to favorites!", Toast.LENGTH_SHORT).show();
                });
            }
        }
        /*
        else if (holder instanceof AdViewHolder) {

            AdViewHolder adsHolder = (AdViewHolder) holder;

            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (connectivityManager != null) {
                NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
                if (networkInfo != null && networkInfo.isConnectedOrConnecting()) {
                    // Internet available, load ads
                    AdLoader adLoader = new AdLoader.Builder(context, "ca-app-pub-4541295843689944/3797734658")
                            .forNativeAd(adsHolder.templateView::setNativeAd)
                            .build();
                    adLoader.loadAd(new AdRequest.Builder().build());

                    adsHolder.templateView.setVisibility(View.VISIBLE);
                    adsHolder.adsItem.setVisibility(View.VISIBLE);
                } else {
                    // No internet, hide ads
                    adsHolder.templateView.setVisibility(View.GONE);
                    adsHolder.adsItem.setVisibility(View.GONE);
                }
            }

        }

         */
        else if (holder instanceof AdViewHolder) {
            AdViewHolder adsHolder = (AdViewHolder) holder;

            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            boolean isConnected = false;

            if (connectivityManager != null) {
                NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
                isConnected = (networkInfo != null && networkInfo.isConnected());
            }

            if (isConnected) {
                // Load and show ad
                AdLoader adLoader = new AdLoader.Builder(context, "ca-app-pub-4541295843689944/3797734658")
                        .forNativeAd(nativeAd -> {
                            adsHolder.templateView.setNativeAd(nativeAd);
                            adsHolder.templateView.setVisibility(View.GONE);
                            adsHolder.adsItem.setVisibility(View.GONE);
                        })
                        .withAdListener(new AdListener() {
                            @Override
                            public void onAdFailedToLoad(LoadAdError adError) {
                                // Hide if ad fails
                                adsHolder.templateView.setVisibility(View.GONE);
                                adsHolder.adsItem.setVisibility(View.GONE);
                            }
                        })
                        .build();

                adLoader.loadAd(new AdRequest.Builder().build());
            } else {
                // No internet, hide ad views
                adsHolder.templateView.setVisibility(View.GONE);
                adsHolder.adsItem.setVisibility(View.GONE);
            }
        }

    }

    @Override
    public int getItemCount() {
        int adsCount = imageResources.size() / 4;
        return imageResources.size() + adsCount;
    }

    public static class ItemViewHolder_C extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_C(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }

    public static class ItemViewHolder_O extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_O(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }
    public static class ItemViewHolder_T extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_T(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }

    public static class ItemViewHolder_F extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_F(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }
    public static class ItemViewHolder_S extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_S(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }
    public static class ItemViewHolder_L extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_L(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }

    public static class ItemViewHolder_FU extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_FU(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }

    public static class ItemViewHolder_W extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_W(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }

    public static class ItemViewHolder_B extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_B(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }

    public static class ItemViewHolder_R extends RecyclerView.ViewHolder {
        ImageView itemImage, itemLove;

        public ItemViewHolder_R(View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.ItemImage);
            itemLove = itemView.findViewById(R.id.ItemLove);
        }
    }


    public static class AdViewHolder extends RecyclerView.ViewHolder {
        TemplateView templateView;
        LinearLayout adsItem;
        public AdViewHolder(View itemView) {
            super(itemView);
            templateView = itemView.findViewById(R.id.my_template);
            adsItem = itemView.findViewById(R.id.adsItem);

        }
    }
}
