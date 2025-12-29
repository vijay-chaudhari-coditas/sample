package sample;

import java.io.FileInputStream;
import java.io.IOException;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;

public class Test {
   
    public static void main(String[] args) throws IOException, FirebaseAuthException {
		FileInputStream serviceAccount =
				new FileInputStream("src/main/resources/wayfarer-s-assistance-9af91d9f1b63.json");
		FirebaseOptions options = FirebaseOptions.builder()
				.setProjectId("wayfarer-s-assistance")
				.setCredentials(GoogleCredentials.fromStream(serviceAccount))
				.build();
		FirebaseApp.initializeApp(options);
		String idToken = "eyJhbGciOiJSUzI1NiIsImtpZCI6ImNlMzcxNzMwZWY4NmViYTI5YTUyMTJkOWI5NmYzNjc1NTA0ZjYyYmMiLCJ0eXAiOiJKV1QifQ.eyJuYW1lIjoiVmlqYXkgQ2hhdWRoYXJpIiwicGljdHVyZSI6Imh0dHBzOi8vbGgzLmdvb2dsZXVzZXJjb250ZW50LmNvbS9hL0FDZzhvY0tXZ1RONXNLTjYzWjdrbkRaVVVwb1lQSXJXSlJhQi1GRDRtRGNOU25MeTN5Y0NhOTFaPXM5Ni1jIiwiaXNzIjoiaHR0cHM6Ly9zZWN1cmV0b2tlbi5nb29nbGUuY29tL3dheWZhcmVyLXMtYXNzaXN0YW5jZSIsImF1ZCI6IndheWZhcmVyLXMtYXNzaXN0YW5jZSIsImF1dGhfdGltZSI6MTcyMzU1NTY1MSwidXNlcl9pZCI6IkZDMjNaU1JJQkRmZG5sOGFGRElrSmFMWDVabTIiLCJzdWIiOiJGQzIzWlNSSUJEZmRubDhhRkRJa0phTFg1Wm0yIiwiaWF0IjoxNzIzNTU1NjUxLCJleHAiOjE3MjM1NTkyNTEsImVtYWlsIjoidmFjaGF1ZGhhcmkyNkBnbWFpbC5jb20iLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiZmlyZWJhc2UiOnsiaWRlbnRpdGllcyI6eyJnb29nbGUuY29tIjpbIjExNzE5MzU4MTg5ODQyMDk4MzIwNCJdLCJlbWFpbCI6WyJ2YWNoYXVkaGFyaTI2QGdtYWlsLmNvbSJdfSwic2lnbl9pbl9wcm92aWRlciI6Imdvb2dsZS5jb20ifX0.atd2-3mhh1r5k6nZ7gsEwSj0N_Cb29pLEl1KbFmAADNqCKsXerxZ61qhgmohbfy4ay0XCq0njsaRKgBHvMqqCNGeAOTNk56sy8YLw4CtmtcdLT30JT7G1SjwJPbGrnd_KjWS_7eyJV-Ac6IiC7gQxx_oFscakFDylI6MnYL59BAkyLXomVuuGFr1CajivU22d7NoSP2LK0bWE-1uaGYfg3O88_p9l-dPjGJSV43QajRShoKXMG7XiY_z-LQwFAWH6fHKyFjArf0fvuuPg_tTyoUvPfh_7_k_mX7RNtLFOK4kxlhF_fw_wuQvwjvCvbs6QpLuqLA9zEmixOKopWdFCQ";
		FirebaseToken token = FirebaseAuth.getInstance().verifyIdToken(idToken);

		// Print individual fields
		System.out.println("UID: " + token.getUid());
		System.out.println("Email: " + token.getEmail());
		System.out.println("Name: " + token.getName());
		System.out.println("Email Verified: " + token.isEmailVerified());
		System.out.println("Issuer: " + token.getIssuer());
		System.out.println("Claims: " + token.getClaims());
    }
}
