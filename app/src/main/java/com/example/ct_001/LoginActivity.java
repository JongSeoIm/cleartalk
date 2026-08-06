package com.example.ct_001;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class LoginActivity extends AppCompatActivity {

    private static final String LOGIN_PREFERENCES = "login_preferences";
    private static final String SAVED_EMAIL = "saved_email";

    private EditText emailInput;
    private EditText passwordInput;
    private ImageView passwordToggle;
    private Button loginButton;
    private CheckBox rememberEmailCheckBox;
    private TextView forgotPasswordLabel;
    private TextView signupLabel;
    private FirebaseAuth auth;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        auth = FirebaseAuth.getInstance();
        preferences = getSharedPreferences(LOGIN_PREFERENCES, MODE_PRIVATE);

        initializeUI();
        setupPasswordToggle();
        setupLoginButton();
        setupForgotPasswordLabel();
        setupSignupLabel();
    }

    private void initializeUI() {
        emailInput = findViewById(R.id.username_input);
        passwordInput = findViewById(R.id.password_input);
        passwordToggle = findViewById(R.id.password_toggle);
        loginButton = findViewById(R.id.login_button);
        rememberEmailCheckBox = findViewById(R.id.remember_me);
        forgotPasswordLabel = findViewById(R.id.forgot_password);
        signupLabel = findViewById(R.id.signup_label);

        passwordInput.setImeOptions(EditorInfo.IME_ACTION_DONE);
        passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        String savedEmail = preferences.getString(SAVED_EMAIL, "");
        if (!savedEmail.isEmpty()) {
            emailInput.setText(savedEmail);
            rememberEmailCheckBox.setChecked(true);
        }
    }

    private void setupPasswordToggle() {
        passwordToggle.setOnClickListener(v -> {
            int passwordType = InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD;
            if (passwordInput.getInputType() == passwordType) {
                passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                passwordToggle.setImageResource(R.drawable.ic_visibility_off);
            } else {
                passwordInput.setInputType(passwordType);
                passwordToggle.setImageResource(R.drawable.ic_visibility);
            }
            passwordInput.setSelection(passwordInput.getText().length());
        });
    }

    private void setupLoginButton() {
        loginButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                showToast("이메일과 비밀번호를 입력하세요.");
                return;
            }

            handleLogin(email, password);
        });
    }

    private void handleLogin(String email, String password) {
        loginButton.setEnabled(false);

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    loginButton.setEnabled(true);

                    if (!task.isSuccessful()) {
                        showToast("로그인에 실패했습니다. 입력 정보를 확인하세요.");
                        return;
                    }

                    FirebaseUser user = auth.getCurrentUser();
                    if (user == null || !user.isEmailVerified()) {
                        auth.signOut();
                        showToast("이메일 인증을 완료한 뒤 로그인하세요.");
                        return;
                    }

                    if (rememberEmailCheckBox.isChecked()) {
                        preferences.edit().putString(SAVED_EMAIL, email).apply();
                    } else {
                        preferences.edit().remove(SAVED_EMAIL).apply();
                    }

                    startActivity(new Intent(this, MainActivity.class));
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                    finish();
                });
    }

    private void setupForgotPasswordLabel() {
        forgotPasswordLabel.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            if (email.isEmpty()) {
                showToast("비밀번호를 재설정할 이메일을 입력하세요.");
                return;
            }

            auth.sendPasswordResetEmail(email)
                    .addOnSuccessListener(unused -> showToast("비밀번호 재설정 이메일을 전송했습니다."))
                    .addOnFailureListener(error -> showToast("재설정 이메일을 전송하지 못했습니다."));
        });
    }

    private void setupSignupLabel() {
        signupLabel.setOnClickListener(v -> {
            startActivity(new Intent(this, SignupActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
