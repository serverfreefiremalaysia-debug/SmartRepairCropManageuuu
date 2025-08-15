package com.soumitro.smartrepair

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.soumitro.smartrepair.databinding.ItemRepairLogBinding

class RepairLogAdapter(private val logs: List<Map<String, String>>) :
    RecyclerView.Adapter<RepairLogAdapter.LogViewHolder>() {

    inner class LogViewHolder(val binding: ItemRepairLogBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val binding = ItemRepairLogBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LogViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        val log = logs[position]
        holder.binding.tvModel.text = "মডেল: ${log["model"]}"
        holder.binding.tvIssue.text = "সমস্যা: ${log["issue"]}"
        holder.binding.tvTemp.text = "তাপমাত্রা: ${log["temperature"]}"
    }

    override fun getItemCount(): Int = logs.size
}