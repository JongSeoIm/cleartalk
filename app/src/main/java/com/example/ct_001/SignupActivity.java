package com.example.ct_001;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

import java.util.regex.Pattern;

public class SignupActivity extends AppCompatActivity {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z\\d]).{8,20}$"
    );

    private EditText emailInput;
    private EditText passwordInput;
    private EditText passwordConfirmInput;
    private EditText nicknameInput;
    private Button signupButton;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign);

        auth = FirebaseAuth.getInstance();
        emailInput = findViewById(R.id.username_input);
        passwordInput = findViewById(R.id.password_input);
        passwordConfirmInput = findViewById(R.id.password_confirm_input);
        nicknameInput = findViewById(R.id.nickname_input);
        signupButton = findViewById(R.id.submit_signup_button);

        findViewById(R.id.cancel_signup_button).setOnClickListener(v -> finish());
        signupButton.setOnClickListener(v -> createAccount());
    }

    private void createAccount() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();
        String passwordConfirm = passwordConfirmInput.getText().toString();
        String nickname = nicknameInput.getText().toString().trim();

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("올바른 이메일을 입력하세요.");
            return;
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            passwordInput.setError("비밀번호는 8~20자의 영문, 숫자, 특수문자를 포함해야 합니다.");
            return;
        }
        if (!password.equals(passwordConfirm)) {
            passwordConfirmInput.setError("비밀번호가 일치하지 않습니다.");
            return;
        }
        if (nickname.isEmpty()) {
            nicknameInput.setError("닉네임을 입력하세요.");
            return;
        }

        signupButton.setEnabled(false);
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (!task.isSuccessful()) {
                        signupButton.setEnabled(true);
                        showToast("회원가입에 실패했습니다. 이메일을 확인하세요.");
                        return;
                    }

                    FirebaseUser user = auth.getCurrentUser();
                    if (user == null) {
                        signupButton.setEnabled(true);
                        showToast("사용자 정보를 확인하지 못했습니다.");
                        return;
                    }

                    UserProfileChangeRequest profile = new UserProfileChangeRequest.Builder()
                            .setDisplayName(nickname)
                            .build();

                    user.updateProfile(profile)
                            .addOnCompleteListener(profileTask ->
                                    user.sendEmailVerification().addOnCompleteListener(mailTask -> {
                                        auth.signOut();
                                        showToast("회원가입이 완료되었습니다. 인증 이메일을 확인하세요.");
                                        finish();
                                    }));
                });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
