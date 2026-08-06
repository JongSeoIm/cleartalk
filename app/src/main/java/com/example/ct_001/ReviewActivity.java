package com.example.ct_001;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.WriteBatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ReviewActivity extends AppCompatActivity {

    private Toast currentToast;
    private ListView myFavoritesList;
    private FirebaseFirestore firestore;
    private final List<String> favoriteItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

        firestore = FirebaseFirestore.getInstance();
        myFavoritesList = findViewById(R.id.myFavoritesList);

        if (getUserFavorites() == null) {
            showToast("로그인 정보가 만료되었습니다. 다시 로그인하세요.");
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        loadFavoriteItems();

        Button startReviewButton = findViewById(R.id.startReviewButton);
        startReviewButton.setOnClickListener(v -> startRandomReview());

        Button clearResultsButton = findViewById(R.id.clearResultsButton);
        clearResultsButton.setOnClickListener(v -> clearFavoriteItems());

        setupNavigationButtons();
    }

    private void startRandomReview() {
        if (favoriteItems.isEmpty()) {
            showToast("즐겨찾기 항목이 없습니다.");
            return;
        }

        String randomKeyword = favoriteItems.get(new Random().nextInt(favoriteItems.size()));
        Intent intent = new Intent(this, LearningActivity_1.class);
        intent.putExtra("keyword", randomKeyword);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    private void clearFavoriteItems() {
        CollectionReference favorites = getUserFavorites();
        if (favorites == null) {
            return;
        }

        favorites.get()
                .addOnSuccessListener(snapshot -> {
                    WriteBatch batch = firestore.batch();
                    snapshot.getDocuments().forEach(document -> batch.delete(document.getReference()));

                    batch.commit()
                            .addOnSuccessListener(unused -> {
                                favoriteItems.clear();
                                updateFavoriteList();
                                showToast("모든 즐겨찾기를 삭제했습니다.");
                            })
                            .addOnFailureListener(error -> showToast("즐겨찾기를 삭제하지 못했습니다."));
                })
                .addOnFailureListener(error -> showToast("즐겨찾기를 불러오지 못했습니다."));
    }

    private void setupNavigationButtons() {
        setupNavigationButton(R.id.learnButton, MainActivity.class, false);
        setupNavigationButton(R.id.reviewButton, null, true);
        setupNavigationButton(R.id.performanceButton, ProgressActivity.class, false);
    }

    private void setupNavigationButton(int buttonId, Class<?> targetActivity, boolean isCurrent) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            if (isCurrent) {
                showToast("현재 화면입니다.");
            } else if (targetActivity != null) {
                startActivity(new Intent(this, targetActivity));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }

    private void loadFavoriteItems() {
        CollectionReference favorites = getUserFavorites();
        if (favorites == null) {
            return;
        }

        favorites.orderBy("createdAt")
                .get()
                .addOnSuccessListener(snapshot -> {
                    favoriteItems.clear();
                    snapshot.getDocuments().forEach(document -> {
                        String keyword = document.getString("keyword");
                        if (keyword != null && !keyword.isEmpty()) {
                            favoriteItems.add(keyword);
                        }
                    });
                    updateFavoriteList();
                })
                .addOnFailureListener(error -> showToast("즐겨찾기를 불러오지 못했습니다."));
    }

    private void updateFavoriteList() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                favoriteItems
        );
        myFavoritesList.setAdapter(adapter);
    }

    private CollectionReference getUserFavorites() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            return null;
        }

        return firestore.collection("users")
                .document(user.getUid())
                .collection("favorites");
    }

    private void showToast(String message) {
        if (currentToast != null) {
            currentToast.cancel();
        }
        currentToast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        currentToast.show();
    }
}
