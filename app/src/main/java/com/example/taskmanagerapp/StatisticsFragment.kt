package com.example.taskmanagerapp

import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.os.Bundle
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp

class StatisticsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Этот фрагмент полностью на Compose, внутри мы встраиваем XML через AndroidView
        return ComposeView(requireContext()).apply {
            setContent {
                MaterialTheme {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Статистика задач", style = MaterialTheme.typography.h5)

                        // XML внутри Compose (файл fragment_stats_xml.xml)
                        AndroidView(factory = {
                            inflater.inflate(R.layout.fragment_stats_xml, null)
                        })
                    }
                }
            }
        }
    }
}
