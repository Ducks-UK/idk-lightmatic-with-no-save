import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Line2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;

public class OverlayIcon
{
    private static final String ICON_PATH = "assets/litematica/icon.png";

    public static void main(String[] args) throws Exception
    {
        if (args.length != 2)
        {
            throw new IllegalArgumentException("Usage: OverlayIcon INPUT.jar OUTPUT.png");
        }

        BufferedImage image;
        try (ZipFile jar = new ZipFile(args[0]))
        {
            ZipEntry entry = jar.getEntry(ICON_PATH);
            if (entry == null)
            {
                throw new IllegalStateException("Input jar is missing " + ICON_PATH);
            }

            try (InputStream input = jar.getInputStream(entry))
            {
                image = ImageIO.read(input);
            }
        }

        if (image == null)
        {
            throw new IllegalStateException("Could not decode the Litematica icon");
        }

        Graphics2D graphics = image.createGraphics();
        try
        {
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            float scale = Math.min(image.getWidth(), image.getHeight());
            float centerX = image.getWidth() / 2.0f;
            float centerY = image.getHeight() / 2.0f;
            float radiusX = image.getWidth() * 0.33f;
            float radiusY = image.getHeight() * 0.33f;
            float strokeWidth = scale * 0.19f;

            graphics.setStroke(new BasicStroke(strokeWidth * 1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            graphics.setColor(new Color(255, 255, 255, 230));
            drawX(graphics, centerX, centerY, radiusX, radiusY);

            graphics.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            graphics.setColor(new Color(230, 20, 20, 255));
            drawX(graphics, centerX, centerY, radiusX, radiusY);
        }
        finally
        {
            graphics.dispose();
        }

        File output = new File(args[1]);
        File parent = output.getParentFile();
        if (parent != null && !parent.isDirectory() && !parent.mkdirs())
        {
            throw new IllegalStateException("Could not create " + parent);
        }

        if (!ImageIO.write(image, "PNG", output))
        {
            throw new IllegalStateException("No PNG writer is available");
        }
    }

    private static void drawX(Graphics2D graphics, float centerX, float centerY, float radiusX, float radiusY)
    {
        graphics.draw(new Line2D.Float(centerX - radiusX, centerY - radiusY,
                                       centerX + radiusX, centerY + radiusY));
        graphics.draw(new Line2D.Float(centerX + radiusX, centerY - radiusY,
                                       centerX - radiusX, centerY + radiusY));
    }
}
