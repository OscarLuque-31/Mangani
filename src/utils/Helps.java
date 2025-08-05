package utils;

public class Helps {
	
	public static void viewHelpMain() {
		System.out.println("""
				Mangani - Gestor de manga y anime desde la consola.
				
				Uso: mangani <comando> [argumentos...] [opciones...]
				
				---------------------------------------------------------------------
				COMANDOS PRINCIPALES
				---------------------------------------------------------------------
				  manga <acción>       Gestiona todo lo relacionado con el manga.
				  anime <acción>       Gestiona todo lo relacionado con el anime.
				  config [clave] [val] Gestiona la configuración de la herramienta.
				  proveedores          Lista todas las fuentes de contenido disponibles.

				ACCIONES (para manga/anime)
				  buscar <"término">   Busca una serie por su nombre.
				  info <nombre|id>     Muestra información detallada de una serie.
				  descargar <nombre|id>  Descarga capítulos o episodios de una serie.
				
				---------------------------------------------------------------------
				OPCIONES (FLAGS)
				---------------------------------------------------------------------
				  -c, --capitulos <rango>   Especifica capítulos de manga (ej: "10", "50-60", "95+").
				  -e, --episodios <rango>   Especifica episodios de anime.
				  --latest                  Descarga solo el último capítulo o episodio disponible.
				  -p, --proveedor <nombre>  Usa un proveedor específico para la acción.
				  -f, --formato <formato>   Formato de salida para manga (ej: cbz, pdf, folder).
				  -d, --directorio <ruta>   Carpeta de descarga temporal para esta operación.
				  --no-confirm              Salta cualquier pregunta de confirmación (modo automático).
				
				---------------------------------------------------------------------
				EJEMPLO DE USO
				---------------------------------------------------------------------
				  mangani manga descargar "berserk" --latest -p "MangaDex" -f cbz
				
				""");
	}

}
