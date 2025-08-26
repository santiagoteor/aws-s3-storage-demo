import org.jclouds.ContextBuilder;
import org.jclouds.blobstore.BlobStore;
import org.jclouds.blobstore.BlobStoreContext;
import org.jclouds.domain.Location;
import java.util.Set;

public class BucketCreation {

    public static void createBucket(String accessKey, String secretKey, String bucketName, String region) {
        try (BlobStoreContext context = ContextBuilder.newBuilder("aws-s3")
                .credentials(accessKey, secretKey) // Pass credentials here
                .buildView(BlobStoreContext.class)) {

            BlobStore blobStore = context.getBlobStore();

            // Get the location for the specified region
            Set<? extends Location> locations = blobStore.listAssignableLocations();
            Location targetLocation = locations.stream()
                    .filter(location -> location.getId().equals(region))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Region not found: " + region));

            // Create the bucket in the specified region
            blobStore.createContainerInLocation(targetLocation, bucketName);

            System.out.println("Bucket " + bucketName + " created successfully in " + region);

        } catch (Exception e) {
            System.err.println("Failed to create bucket " + bucketName + " in " + region);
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

        // Define the bucket names and regions
        String[][] bucketsInfo = {
                {"jbucket-santej-nicgar-1", "eu-north-1"},
                {"jbucket-santej-nicgar-2", "eu-central-1"},
                {"jbucket-santej-nicgar-3", "eu-west-1"}
        };

        // Create each bucket
        for (String[] bucketInfo : bucketsInfo) {
            String bucketName = bucketInfo[0];
            String region = bucketInfo[1];
            createBucket(accessKey, secretKey, bucketName, region);
        }
    }
}
