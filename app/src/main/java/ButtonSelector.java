import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pz91valovmaximpr23101.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ButtonSelector {
    private Button lastSelectedButton = null;
    private final List<Button> addressButtons = new ArrayList<>();

    // Инициализация всех кнопок
    public void initAddressButtons(Button address1, Button address2, Button address3,
                                   Button address4, Button address5, Button address6) {
        Collections.addAll(addressButtons, address1, address2, address3, address4, address5, address6);
        setupButtonListeners();
    }

    private void setupButtonListeners() {
        for (Button button : addressButtons) {
            button.setOnClickListener(v -> handleButtonClick((Button) v));
        }
    }

    private void handleButtonClick(Button clickedButton) {
        // Если нажата уже выбранная кнопка - ничего не делаем
        if (clickedButton == lastSelectedButton) {
            return;
        }

        // Сбрасываем предыдущую выбранную кнопку
        if (lastSelectedButton != null) {
            resetButton(lastSelectedButton);
        }

        // Устанавливаем новую выбранную кнопку
        setButtonSelected(clickedButton);
        lastSelectedButton = clickedButton;
    }

    private void setButtonSelected(Button button) {
        // Устанавливаем выделенный фон и цвет текста
        button.setBackgroundResource(R.drawable.address_clickedtrue);
        button.setTextColor(ContextCompat.getColor(button.getContext(), R.color.white));
    }

    private void resetButton(Button button) {
        // Возвращаем обычный фон и цвет текста
        button.setBackgroundResource(R.drawable.address_clicked);
        button.setTextColor(ContextCompat.getColor(button.getContext(), R.color.second));
    }

    // Метод для сброса всех кнопок
    public void resetAllButtons() {
        for (Button button : addressButtons) {
            resetButton(button);
        }
        lastSelectedButton = null;
    }
}
