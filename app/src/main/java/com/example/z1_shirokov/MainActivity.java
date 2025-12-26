package com.example.z1_shirokov;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Объявляем все элементы
    private TextView textName, textGroup;
    private ImageView imageView;
    private Button btnToggleText;
    private ImageButton btnToggleImage;

    // Флаги для отслеживания видимости
    private boolean isTextVisible = true;
    private boolean isImageVisible = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим все элементы по их ID
        textName = findViewById(R.id.textName);
        textGroup = findViewById(R.id.textGroup);
        imageView = findViewById(R.id.imageView);
        btnToggleText = findViewById(R.id.btnToggleText);
        btnToggleImage = findViewById(R.id.btnToggleImage);

        // Обработчик для кнопки "Скрыть/Показать текст"
        btnToggleText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleTextVisibility();
            }
        });

        // Обработчик для кнопки с иконкой
        btnToggleImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleImageVisibility();
            }
        });
    }

    // Метод для скрытия/показа текстов
    private void toggleTextVisibility() {
        if (isTextVisible) {
            // Скрываем тексты
            textName.setVisibility(View.INVISIBLE);
            textGroup.setVisibility(View.INVISIBLE);
            // Меняем текст кнопки
            btnToggleText.setText("Показать текст");
        } else {
            // Показываем тексты
            textName.setVisibility(View.VISIBLE);
            textGroup.setVisibility(View.VISIBLE);
            // Возвращаем исходный текст кнопки
            btnToggleText.setText("Скрыть текст");
        }
        // Инвертируем флаг
        isTextVisible = !isTextVisible;
    }

    // Метод для скрытия/показа картинки
    private void toggleImageVisibility() {
        if (isImageVisible) {
            // Скрываем картинку
            imageView.setVisibility(View.INVISIBLE);
        } else {
            // Показываем картинку
            imageView.setVisibility(View.VISIBLE);
        }
        // Инвертируем флаг
        isImageVisible = !isImageVisible;
    }
}