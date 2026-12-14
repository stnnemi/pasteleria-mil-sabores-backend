package cl.sakuramarket.sakura_market_backend.config;

import cl.sakuramarket.sakura_market_backend.model.*;
import cl.sakuramarket.sakura_market_backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;
    private final CategoriaRepository categoriaRepo;
    private final ProductoRepository productoRepo;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepo,
                           CategoriaRepository categoriaRepo,
                           ProductoRepository productoRepo,
                           PasswordEncoder passwordEncoder) {
        this.usuarioRepo = usuarioRepo;
        this.categoriaRepo = categoriaRepo;
        this.productoRepo = productoRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepo.count() == 0) {
            usuarioRepo.save(new Usuario("Administrador", "Mil Sabores", "admin@milsabores.cl", passwordEncoder.encode("admin123"), Rol.ADMINISTRADOR));
            usuarioRepo.save(new Usuario("Vendedor", "Mil Sabores", "vendedor@milsabores.cl", passwordEncoder.encode("vendedor123"), Rol.VENDEDOR));
            usuarioRepo.save(new Usuario("Cliente", "Prueba", "cliente@milsabores.cl", passwordEncoder.encode("user123"), Rol.CLIENTE));
        }

        if (categoriaRepo.count() == 0 && productoRepo.count() == 0) {
            Categoria tortas = categoriaRepo.save(new Categoria("Tortas", "Tortas artesanales para toda ocasión y celebraciones"));
            Categoria postres = categoriaRepo.save(new Categoria("Postres", "Cheesecakes, tiramisú y tartaletas frescas"));
            Categoria panaderia = categoriaRepo.save(new Categoria("Panadería Dulce", "Cupcakes, rollos de canela y bollería horneada del día"));

            productoRepo.save(new Producto(tortas, "Torta de Chocolate Ganache", "Bizcocho húmedo de cacao con relleno y cobertura de ganache belga.", 18990, 12, "/src/assets/img/torta-chocolate.png"));
            productoRepo.save(new Producto(tortas, "Torta Mil Hojas Manjar", "Crujientes capas de hojarasca artesanal rellenas con manjar de campo.", 16500, 10, "/src/assets/img/torta-milhojas.png"));
            productoRepo.save(new Producto(tortas, "Torta Tres Leches Tradicional", "Bizcocho esponjoso bañado en tres leches con merengue suave.", 15990, 15, "/src/assets/img/torta-tresleches.png"));
            productoRepo.save(new Producto(tortas, "Torta Selva Negra", "Bizcocho de chocolate, crema chantilly y cerezas maceradas.", 17990, 8, "/src/assets/img/torta-selvanegra.png"));
            productoRepo.save(new Producto(postres, "Cheesecake de Frutos Rojos", "Base crocante de galleta con crema de queso y salsa de berries.", 12990, 18, "/src/assets/img/cheesecake-frutos.png"));
            productoRepo.save(new Producto(postres, "Tiramisú Italiano Artesanal", "Postre clásico con galletas savoiardi, café espresso y mascarpone.", 4990, 22, "/src/assets/img/tiramisu.png"));
            productoRepo.save(new Producto(postres, "Pie de Limón Merengue", "Masa sablé crujiente con crema de limón natural y merengue dorado.", 11500, 14, "/src/assets/img/pie-limon.png"));
            productoRepo.save(new Producto(panaderia, "Caja 6 Cupcakes Vainilla", "Cupcakes esponjosos de vainilla decorados con buttercream.", 8990, 20, "/src/assets/img/cupcakes-vainilla.png"));
            productoRepo.save(new Producto(panaderia, "Rollo de Canela Glaseado", "Masa brioche horneada con canela ceilan y glaseado de queso crema.", 2990, 30, "/src/assets/img/rollo-canela.png"));
            productoRepo.save(new Producto(panaderia, "Croissant de Almendras", "Hojaldre francés relleno con crema frangipane y almendras laminadas.", 3490, 25, "/src/assets/img/croissant-almendras.png"));
        }
    }
}