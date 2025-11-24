package com.example.weatherreporter.ui.urban;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherreporter.R;
import com.example.weatherreporter.databinding.ActivityUrbanManagerBinding;
import com.example.weatherreporter.databinding.UrbanItemBinding;
import com.example.weatherreporter.model.Urban;
import com.example.weatherreporter.viewmodel.UrbanViewModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class UrbanManagerActivity extends AppCompatActivity {

    private ActivityUrbanManagerBinding binding;
    private UrbanManagerActivity.UrbanListAdapter adapter;
    private UrbanViewModel viewModel;

    private Gson gson;
    private List<Urban> preData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityUrbanManagerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.editTitle.setVisibility(INVISIBLE);
        binding.urbanEdit.setVisibility(INVISIBLE);

        binding.search.setOnClickListener(v -> {
            v.setEnabled(false);

            getSupportFragmentManager()
                    .beginTransaction()
                    .setReorderingAllowed(true)
                    .setCustomAnimations(
                            R.anim.urban_select_in,
                            R.anim.urban_select_out,
                            R.anim.urban_select_in,
                            R.anim.urban_select_out
                    )
                    .replace(R.id.urban_select, new UrbanSelectFragment())
                    .addToBackStack(null)
                    .commit();

            new Handler(Looper.getMainLooper()).postDelayed(() -> v.setEnabled(true), 300);
        });

        gson = new Gson();
        SharedPreferences prefs = getSharedPreferences("urban", Context.MODE_PRIVATE);
        preData = gson.fromJson(prefs.getString("urban", null), new TypeToken<List<Urban>>(){}.getType());

        viewModel = new ViewModelProvider(this).get(UrbanViewModel.class);
        viewModel.urban.observe(this, data -> {
            adapter.setUrbanList(data);
            prefs.edit().putString("urban", gson.toJson(data)).apply();
        });

        if(preData == null) preData = new ArrayList<>();
        viewModel.addUrban(preData);
        viewModel.updateUrban(preData);

        binding.urbanList.setLayoutManager(new LinearLayoutManager(this));
        adapter = new UrbanManagerActivity.UrbanListAdapter(this, preData == null ? new ArrayList<>() : preData);
        binding.urbanList.setAdapter(adapter);

        binding.all.setOnClickListener(v -> adapter.checkAll(true));

        binding.finish.setOnClickListener(v -> {
            adapter.playAnimation(false);
            binding.editTitle.setVisibility(INVISIBLE);
            binding.defaultTitle.setVisibility(VISIBLE);

            binding.all.setAlpha(1f);
            binding.all.animate()
                    .alpha(0f)
                    .setDuration(300)
                    .start();
            binding.all.setVisibility(INVISIBLE);

            binding.selectItem.setAlpha(1f);
            binding.selectItem.animate()
                    .alpha(0f)
                    .setDuration(300)
                    .start();
            binding.selectItem.setVisibility(INVISIBLE);

            binding.finish.setAlpha(1f);
            binding.finish.animate()
                    .alpha(0f)
                    .setDuration(300)
                    .start();
            binding.finish.setVisibility(INVISIBLE);

            binding.urbanEdit.setVisibility(INVISIBLE);
        });

        binding.editFragment.getRoot().setOnClickListener(v -> {
            viewModel.deleteCheckedUrban();
            binding.finish.callOnClick();
        });

        binding.defaultTitle.setOnMenuItemClickListener(item -> {
            if(item.getItemId() == R.id.more) {
                item.setEnabled(false);

                getSupportFragmentManager()
                        .beginTransaction()
                        .setReorderingAllowed(true)
                        .setCustomAnimations(
                                R.anim.urban_select_in,
                                R.anim.urban_select_out,
                                R.anim.urban_select_in,
                                R.anim.urban_select_out
                        )
                        .replace(R.id.urban_select, new UrbanSelectFragment())
                        .addToBackStack(null)
                        .commit();

                new Handler(Looper.getMainLooper()).postDelayed(() -> item.setEnabled(true), 300);
                // Handler是消息队列工具
                // 向getMainLooper主线程丢一个300ms后执行的任务

                return true;
            } else if(item.getItemId() == R.id.edit) {
                adapter.playAnimation(true);
                adapter.checkAll(false);

                binding.editTitle.setVisibility(VISIBLE);
                binding.defaultTitle.setVisibility(INVISIBLE);

                binding.urbanEdit.setVisibility(VISIBLE);

                binding.all.setVisibility(VISIBLE);
                binding.all.setAlpha(0f);
                binding.all.animate()
                        .alpha(1f)
                        .setDuration(300)
                        .start();

                binding.selectItem.setVisibility(VISIBLE);
                binding.selectItem.setAlpha(0f);
                binding.selectItem.animate()
                        .alpha(1f)
                        .setDuration(300)
                        .start();

                binding.finish.setVisibility(VISIBLE);
                binding.finish.setAlpha(0f);
                binding.finish.animate()
                        .alpha(1f)
                        .setDuration(300)
                        .start();

                return true;
            }
            return false;
        });
    }

    private class UrbanListAdapter extends RecyclerView.Adapter<UrbanListAdapter.UrbanListHolder>{

        private final Context context;
        private final List<Urban> urbanList;

        private UrbanListAdapter(Context context, List<Urban> urbanList) {
            this.context = context;
            this.urbanList = urbanList;
        }

        @NonNull
        @Override
        public UrbanListHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            UrbanItemBinding itemBinding = UrbanItemBinding.inflate(inflater, parent, false);
            return new UrbanListHolder(itemBinding);
        }

        @SuppressLint("ClickableViewAccessibility")
        @Override
        public void onBindViewHolder(@NonNull UrbanListHolder holder, int position) {
            Urban urban = urbanList.get(position);
            holder.binding.urbanName.setText(urban.getName());
            holder.binding.urbanTemperature.setText(urban.getTemperature());
            holder.binding.urbanBackground.setImageResource(urban.getBackground().getTab());
            holder.binding.urban.setOnClickListener(v -> {
                 Intent intent = new Intent(context, UrbanWeatherActivity.class);
                 intent.putExtra("urban", urban);
                 startActivity(intent);
            });
            holder.binding.urban.setOnTouchListener((v, event) -> {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        v.animate()
                                .scaleX(0.96f)
                                .scaleY(0.96f)
                                .setDuration(100)
                                .start();
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        v.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .start();
                        if (event.getAction() == MotionEvent.ACTION_UP) {
                            float x = event.getX();
                            float y = event.getY();
                            if (x >= 0 && x <= v.getWidth() && y >= 0 && y <= v.getHeight()) {
                                v.performClick();
                            }
                        }
                        return true;
                }
                return false;
            });

            holder.binding.urbanYesorno.setOnCheckedChangeListener(null);
            holder.binding.urbanYesorno.setChecked(urban.isChecked());
            holder.binding.urbanYesorno.setOnCheckedChangeListener((buttonView, isChecked) -> urban.setChecked(isChecked));

            if (urban.isEdited()) {
                holder.binding.urbanYesorno.setVisibility(View.VISIBLE);
                holder.binding.urbanYesorno.animate().alpha(1f).setDuration(300).start();

                holder.binding.urbanName.animate().translationX(125).setDuration(300).start();
                holder.binding.urbanTemperature.animate().alpha(0f).setDuration(300).start();
                holder.binding.Cesius.animate().alpha(0f).setDuration(300).start();

                holder.binding.urbanDrag.setVisibility(View.VISIBLE);
                holder.binding.urbanDrag.animate().alpha(1f).setDuration(300).start();
            } else {
                holder.binding.urbanYesorno.animate().alpha(0f).setDuration(300)
                        .withEndAction(() -> holder.binding.urbanYesorno.setVisibility(View.INVISIBLE)).start();

                holder.binding.urbanName.animate().translationX(0).setDuration(300).start();
                holder.binding.urbanTemperature.animate().alpha(1f).setDuration(300).start();
                holder.binding.Cesius.animate().alpha(1f).setDuration(300).start();

                holder.binding.urbanDrag.animate().alpha(0f).setDuration(300)
                        .withEndAction(() -> holder.binding.urbanDrag.setVisibility(View.INVISIBLE)).start();
            }
        }

        @Override
        public int getItemCount() {
            return urbanList.size();
        }

        public void playAnimation(boolean toEdit) {
            for (Urban item : urbanList) {
                item.setEdited(toEdit);
            }
            notifyDataSetChanged();
        }

        public void checkAll(boolean toCheck) {
            for (int i = 0; i < urbanList.size(); i++) {
                Urban urban = urbanList.get(i);
                if (urban.isChecked() != toCheck) {
                    urban.setChecked(toCheck);
                    notifyItemChanged(i);
                }
            }
        }
        // 播放进入编辑界面的动画和全部勾选传入的boolean逻辑上有点奇怪

        public void setUrbanList(List<Urban> urbanList) {
            this.urbanList.clear();
            this.urbanList.addAll(urbanList);
            notifyDataSetChanged();
        }

        private class UrbanListHolder extends RecyclerView.ViewHolder {

            private final UrbanItemBinding binding;

            public UrbanListHolder(@NonNull UrbanItemBinding binding) {
                super(binding.getRoot());
                this.binding = binding;

                binding.urbanYesorno.setVisibility(GONE);
                binding.urbanDrag.setVisibility(GONE);
            }
        }
    }
}