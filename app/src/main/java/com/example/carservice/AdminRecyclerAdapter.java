package com.example.carservice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog; // Добавляем импорт
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminRecyclerAdapter extends RecyclerView.Adapter<AdminRecyclerAdapter.ViewHolder> {

    private ArrayList<HashMap<String, String>> data;
    private String idColumn;
    private OnItemDeleteListener deleteListener;

    public interface OnItemDeleteListener {
        void onItemDelete(String id);
    }

    public AdminRecyclerAdapter(ArrayList<HashMap<String, String>> data, String idColumn, OnItemDeleteListener listener) {
        this.data = data;
        this.idColumn = idColumn;
        this.deleteListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_admin, parent, false); // <-- свой layout
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HashMap<String, String> row = data.get(position);
        holder.text1.setText(row.getOrDefault("name", "No Name"));

        // Форматируем все поля с переносами строк
        StringBuilder details = new StringBuilder();

        // Для каждой пары ключ-значение в HashMap
        for (String key : row.keySet()) {
            details.append(key).append(" = ").append(row.get(key)).append("\n");
        }

        // Убираем последний перенос строки
        if (details.length() > 0) {
            details.setLength(details.length() - 1);
        }

        holder.text2.setText(details.toString());

        holder.itemView.setOnLongClickListener(v -> {
            String id = row.get(idColumn);
            String name = row.getOrDefault("name", "эту запись");

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Подтверждение удаления")
                    .setMessage("Вы уверены, что хотите удалить \"" + name + "\"?")
                    .setPositiveButton("Да", (dialog, which) -> {
                        deleteListener.onItemDelete(id);
                        Toast.makeText(v.getContext(), "Запись удалена", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Нет", (dialog, which) -> {
                        dialog.dismiss();
                    })
                    .show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView text1, text2;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(R.id.text1);
            text2 = itemView.findViewById(R.id.text2);
        }
    }
}