# AWS S3 Storage Demo (Java + Apache jclouds)

## 📌 Overview
This repository contains Java classes that perform **Amazon S3** bucket & object operations using **Apache jclouds** (Blobstore API + aws-s3 provider).  
It organizes your existing files into a simple **Maven** project so you can build a fat-jar and run commands easily.

Classes included (from your upload):
- `BucketCreation.java`
- `BucketListing.java`
- `CredentialTest.java`
- `JavaDeleteObjects.java`
- `JavaUploadFiles.java`

> The `pom.xml` sets `BucketListing` as the default `mainClass`. You can change it to any class that has `public static void main(String[] args)`.

---

## 🛠️ Requirements
- Java 17+
- Maven 3.9+
- AWS credentials available in your environment / AWS profile

---

## ⚙️ Build
```bash
mvn clean package
```
This will produce a shaded jar at `target/aws-s3-storage-jclouds-1.0.0-shaded.jar` that includes dependencies.

---

## ▶️ Run Examples
Replace the main class in the command by editing `pom.xml` if needed, or run with `-cp` specifying a class with `main`.

**List buckets (default main = BucketListing):**
```bash
java -jar target/aws-s3-storage-jclouds-1.0.0-shaded.jar
```

**Use another class as main without changing pom (example JavaUploadFiles):**
```bash
java -cp target/aws-s3-storage-jclouds-1.0.0-shaded.jar JavaUploadFiles <accessKey> <secretKey> <bucket> <localFile> <key>
```

> If your classes expect raw credentials as CLI args, you can pass them; alternatively you can adapt them to read from env (`AWS_ACCESS_KEY_ID`, `AWS_SECRET_ACCESS_KEY`) or a profile.

---

## 🔧 Switching the Main Class (optional)
Edit `pom.xml` and change:
```xml
<mainClass>BucketListing</mainClass>
```
to another class name that contains `public static void main(String[] args)` (e.g., `BucketCreation`).

Then rebuild:
```bash
mvn clean package
```

---

## 🧹 .gitignore
A Java/Maven `.gitignore` is included (ignores `target/`, IDE files, logs, etc.).

---

## 📦 Project Structure
```
aws-s3-storage-demo/
│── src/
│   └── main/
│       └── java/
│           ├── BucketCreation.java
│           ├── BucketListing.java
│           ├── CredentialTest.java
│           ├── JavaDeleteObjects.java
│           └── JavaUploadFiles.java
│── pom.xml
│── .gitignore
│── README.md
```
