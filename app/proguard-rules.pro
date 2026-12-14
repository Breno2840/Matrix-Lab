# Keep rules required by the Matrix SDK will be added after its API is integrated.

# The Matrix Rust SDK resolves this JNI bridge by its exact class and method names.
-keep class org.matrix.rustsdk.Android { *; }
