import org.jclouds.ContextBuilder;
import org.jclouds.blobstore.BlobStore;
import org.jclouds.blobstore.BlobStoreContext;

public class CredentialTest {
    public static void main(String[] args) {
        try (BlobStoreContext context = ContextBuilder.newBuilder("aws-s3").buildView(BlobStoreContext.class)) {
            BlobStore blobStore = context.getBlobStore();
            System.out.println("Successfully connected to AWS S3.");
        } catch (Exception e) {
            System.err.println("Failed to connect to AWS S3. Check your credentials.");
            e.printStackTrace();
        }
    }
}
