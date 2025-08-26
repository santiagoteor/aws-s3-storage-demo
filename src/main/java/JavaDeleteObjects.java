import org.jclouds.ContextBuilder;
import org.jclouds.blobstore.BlobStore;
import org.jclouds.blobstore.BlobStoreContext;

public class JavaDeleteObjects {

    public static boolean deleteObject(String accessKey, String secretKey, String bucketName, String objectName) {
        try (BlobStoreContext context = ContextBuilder.newBuilder("aws-s3")
                .credentials(accessKey, secretKey)
                .buildView(BlobStoreContext.class)) {

            BlobStore blobStore = context.getBlobStore();

            blobStore.removeBlob(bucketName, objectName);
            System.out.println("Object " + objectName + " deleted successfully from bucket " + bucketName);
            return true;

        } catch (Exception e) {
            System.err.println("Failed to delete object " + objectName + " from bucket " + bucketName);
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java JavaDeleteObjects <accessKey> <secretKey>");
            System.exit(1);
        }

        String accessKey = args[0];
        String secretKey = args[1];

        String bucketName = "jbucket-santej-nicgar-3";
        String objectName = "avatar1.png";

        // Delete the object
        deleteObject(accessKey, secretKey, bucketName, objectName);
    }
}
