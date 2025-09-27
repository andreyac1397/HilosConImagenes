package andrey_tarea1_piv;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Cargar_imagenes {
    
//=============METODO PARA SELEECIONAR IMAGENES=============
    public File SeleccionarImagen(){
            
            JFileChooser selector = new JFileChooser();
            selector.setDialogTitle("Seleccione una imagen");

    
            FileNameExtensionFilter filtro = new FileNameExtensionFilter(
            "Imágenes (.jpg, .jpeg, .png)", "jpg", "jpeg", "png"
            );

            selector.setFileFilter(filtro);
            
            int resultado = selector.showOpenDialog(null);
            
            if(resultado == JFileChooser.APPROVE_OPTION){
                return  selector.getSelectedFile();
            }
            
            return null;
    }
    
//=============METODO PARA CARGAR LAS IMAGENES============
    public BufferedImage CargarImagen(File archivo) throws IOException{
    
        if( archivo != null && archivo.exists()) {
            return ImageIO.read(archivo);
    }else{
         throw new IOException("El ARCHIVO NO EXISTE");
            
            }
        }

//=============METODO PARA GUARDAR LAS IMAGENES============
        public boolean GuardarImagen(BufferedImage imagen, File archivoOriginal) {
        try {
            String nombre = archivoOriginal.getName();
            String ruta = archivoOriginal.getParent();

            int punto = nombre.lastIndexOf(".");
            String base = (punto > 0) ? nombre.substring(0, punto) : nombre;
            String extension = (punto > 0) ? nombre.substring(punto + 1) : "png";

            // Buscar un número consecutivo disponible
            int contador = 1;
            File archivoSalida;
            do {
                String nuevoNombre = base + "_" + contador + "." + extension;
                archivoSalida = new File(ruta, nuevoNombre);
                contador++;
            } while (archivoSalida.exists()); // si ya existe, probar con el siguiente número

            // Guardar la imagen en el archivo encontrado
            ImageIO.write(imagen, extension, archivoSalida);
            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar la imagen: " + e.getMessage());
            return false;
        }
    }

}   