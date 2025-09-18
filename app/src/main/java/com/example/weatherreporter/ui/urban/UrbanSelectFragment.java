package com.example.weatherreporter.ui.urban;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;

import com.example.weatherreporter.R;
import com.example.weatherreporter.api.WeatherDataProvider;
import com.example.weatherreporter.databinding.FragmentUrbanSelectBinding;
import com.example.weatherreporter.gson.UrbanGson;
import com.example.weatherreporter.viewmodel.UrbanViewModel;
import com.google.android.material.textview.MaterialTextView;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UrbanSelectFragment extends Fragment {

    private FragmentUrbanSelectBinding binding;
    private UrbanViewModel viewModel;
    private CandidateAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentUrbanSelectBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState){

        viewModel = new ViewModelProvider(requireActivity()).get(UrbanViewModel.class);

        binding.candidateRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new CandidateAdapter(new ArrayList<>());
        binding.candidateRecyclerView.setAdapter(adapter);
        binding.candidateRecyclerView.setVisibility(View.GONE);

        binding.urbanSelectCancel.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        binding.urbanSelectEdit.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE
                    || actionId == EditorInfo.IME_ACTION_SEARCH
                    || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {

                String urban = v.getText().toString();
                doSearch(urban);
                return true;
            }
            return false;
        });

        binding.urbanSelectEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 0) {
                    adapter.setData(Collections.emptyList());
                    binding.candidateRecyclerView.setVisibility(View.GONE);
                    binding.goodIdea.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        binding.haikouUrban.setOnClickListener(v -> {
            binding.urbanSelectEdit.setText("海口");
            doSearch("海口");
        });

        binding.beijingUrban.setOnClickListener(v -> {
            Log.d("debug_log", "binding.beijingUrban.setOnClickListener");
            binding.urbanSelectEdit.setText("北京");
            doSearch("北京");
        });

        binding.xianUrban.setOnClickListener(v -> {
            binding.urbanSelectEdit.setText("西安");
            doSearch("西安");
        });

        binding.moqiUrban.setOnClickListener(v -> {
            binding.urbanSelectEdit.setText("莫力达瓦达斡尔族自治旗");
            doSearch("莫力达瓦达斡尔族自治旗");
        });
    }

    private void doSearch(String urban) {
        WeatherDataProvider.getUrbanAPI(urban, new WeatherDataProvider.ResultCallBack<List<UrbanGson>>() {
            @Override
            public void onResult(List<UrbanGson> data) {
                if(data.size() != 0){
                    binding.candidateRecyclerView.setVisibility(View.VISIBLE);
                    binding.goodIdea.setVisibility(View.GONE);
                }
                adapter.setData(data);
            }
        });
    }

    private class CandidateAdapter extends RecyclerView.Adapter<CandidateAdapter.CandidateHolder> {

        private List<UrbanGson> data;

        private CandidateAdapter(List<UrbanGson> data) {
            this.data = data;
        }

        @NonNull
        @Override
        public CandidateHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            return new CandidateHolder(inflater.inflate(R.layout.candidate_item, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull CandidateHolder holder, int position) {
            UrbanGson item = data.get(position);
            holder.urban.setText(item.toString());

            holder.candidateItem.setOnClickListener(v -> {
                viewModel.getUrban(item); // 核心方法
                requireActivity()
                        .getSupportFragmentManager()
                        .popBackStack();
            });
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        public void setData(List<UrbanGson> data) {
            this.data = data;
            notifyDataSetChanged();
        }

        private class CandidateHolder extends RecyclerView.ViewHolder {

            MaterialTextView urban;
            ViewGroup candidateItem;
            public CandidateHolder(@NonNull View itemView) {
                super(itemView);
                urban = itemView.findViewById(R.id.urban);
                candidateItem = itemView.findViewById(R.id.candidate_item);
            }
        }

    }
}