package com.example.diemtrungbinh

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.diemtrungbinh.ui.theme.DiemtrungbinhTheme
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.*
import kotlin.math.round

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        thanChuongTrinh()
        }
    }
}

@Composable
fun thanChuongTrinh() {
    var mon0 by remember { mutableStateOf("") }
    var mon1 by remember { mutableStateOf("") }
    var mon2 by remember { mutableStateOf("") }
    var diemTB by remember { mutableStateOf("") }
    var xepLoai by remember { mutableStateOf("") }
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize().padding(16.dp),
        contentAlignment = Alignment.Center){
        Column(
            modifier = Modifier.fillMaxWidth().wrapContentHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy ( 15.dp )

        ) {
            Text(text="Tính điểm trung bình",
                fontSize = 30.sp
                )
            OutlinedTextField(
                textStyle = TextStyle(fontSize = 18.sp),
                value = mon0,
                label = {Text("Điểm môn thứ 1")},
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { mon0 = it }
            )

            OutlinedTextField(
                value = mon1,
                textStyle = TextStyle(fontSize = 18.sp),
                label = {Text("Điểm môn thứ 2")},
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { mon1 = it }
            )

            OutlinedTextField(
                value = mon2,
                textStyle = TextStyle(fontSize = 18.sp),
                label = {Text("Điểm môn thứ 3")},
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { mon2 = it }
            )
            Text(
                text = "Điểm trung bình:" + diemTB,
                fontSize = 18.sp
            )
            Text(
                text = "Xếp loại: " + xepLoai,
                fontSize = 18.sp
            )
            Button(onClick = {

                if (mon0.isEmpty() || mon1.isEmpty() || mon2.isEmpty()) {
                    hiencanhbaoToast(context, "Không được để trống ở các ô điểm!")
                    return@Button
                } else if (mon0.toFloatOrNull() == null || mon1.toFloatOrNull() == null || mon2.toFloatOrNull() == null) {
                    hiencanhbaoToast(context, "Chỉ được nhập số")
                    return@Button
                } else if (mon0.toFloat() > 10 || mon0.toFloat() < 0 || mon1.toFloat() > 10 || mon1.toFloat() < 0 || mon2.toFloat() > 10 || mon2.toFloat() < 0) {
                    hiencanhbaoToast(context, "Điểm không thể <0 hoặc >10")
                    return@Button
                }
                diemTB = tinhDiemTrungBinh(mon0.toFloat(), mon1.toFloat(), mon2.toFloat())
                val tmpDiemTB = diemTB.toFloat()
                xepLoai = when {
                    (tmpDiemTB >= 8) -> "Giỏi"
                    (tmpDiemTB >= 6.5) -> "Khá"
                    (tmpDiemTB >= 5.0) -> "Trung Bình"
                    else -> "Yếu"
                }.toString()
            }) {
                Text("Tính Điểm", fontSize = 15.sp)

            }
            Button(
                onClick = {
                    diemTB = ("")
                    mon0 = ("")
                    mon1 = ("")
                    mon2 = ("")
                    xepLoai = ("")
                },
                modifier = Modifier,

            ) {
                Text("Làm lại", fontSize = 15.sp)

            }

        }
    }
}
fun tinhDiemTrungBinh(mon0: Float,mon1:Float, mon2: Float): String{
    var res: Float=(mon0+mon1+mon2)/3
    res=round(res*100)/100
    return res.toString()
}
fun hiencanhbaoToast(context: Context, warningText: String) {
        Toast.makeText(context, warningText, Toast.LENGTH_SHORT).show()
}
