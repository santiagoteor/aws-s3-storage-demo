import org.jclouds.ContextBuilder;
import org.jclouds.blobstore.BlobStore;
import org.jclouds.blobstore.BlobStoreContext;
import org.jclouds.blobstore.domain.PageSet;
import org.jclouds.blobstore.domain.StorageMetadata;

public class BucketListing {

    public static void listBuckets(String accessKey, String secretKey, String region) {
        try (BlobStoreContext context = ContextBuilder.newBuilder("aws-s3")
                .credentials(accessKey, secretKey)
                .buildView(BlobStoreContext.class)) {

            BlobStore blobStore = context.getBlobStore();

            // List all buckets
            System.out.println("Existing buckets in region " + region + ":");
            PageSet<? extends StorageMetadata> buckets = blobStore.list();

            for (StorageMetadata bucket : buckets) {
                System.out.println("  - " + bucket.getName());
            }
        } catch (Exception e) {
            System.err.println("Failed to list buckets in region: " + region);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("No credentials provided");
            System.exit(1);
        }

        String accessKey = args[0];
        String secretKey = args[1];
        String region = "eu-central-1";

        listBuckets(accessKey, secretKey, region);
    }
}
