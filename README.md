Nuestra APP BocadoSolidario: 

Para empezar: Creamos el paquete modelo, que contendrá la información sobre los Usuarios, sobre los packs y sobre las reservas. Hemos creado la familia de usuarios, la cual funciona como herencia, tenemos un usuario(clase madre) la cual es pública y abstracta, esto significa que no podríamos crear un objeto directamente desde esta clase: Colocamos de esta manera para declararla: 

public abstract class Usuario { 
}

Usuario contiene atributos generales de los 3 tipos de usuarios(clases) que podemos tener en la app

1- Comercio: que hace referencia a los locales adheridos al proyecto y quienes facilitan los pack de la comida que quieren donar

2- Beneficiarios: son las personas adheridas al proyecto que estan necesitando esta ayuda.

3- Administradores: quienes autorizan y verifican que la app funcione como debe ser, y conecte todo, quienes verifican los estados.

Estas 3 clases, son por decirlo así: clases hijas que heredan los atributos de usuario (Nombre, Email y Contraseña). 

Otra de las características de Usuario es que también tiene un atributo id que le asigna a cada usuario nuevo un ID, por otro lado tenemos contadorId, el cual es static, esto significa que es un atributo compartido entre todos los objetos de la clase, y cuando cambia, lo hace para todos. Cada vez que se registra un usuario nuevo, sea cualquiera de las clases hijas, él se incrementa como contadorId++, y así cada usuario tiene un valor de id único que no se puede modificar. 

También contiene los getter and setters de los atributos: Nombre, Email, y contrasena. De id solo tenemos el getter porque como mencionamos antes esto no se puede cambiar, asi que quitamos el set. 

Por otro lado, tiene un método llamado getRol(); el cual solicita a las clases hijas que le de un valor obligatoriamente, que se lo indicamos al colocar abstract.

Para señalar que son las clases hijas, cuando la declaramos lo colocamos como: 

public class “nombre de clase hija” extends “nombre de clase madre” {
}

Luego, cada una de estas clases además de los atributos heredados, tiene sus atributos propios y metodos de cada una de ellas. 

Para COMERCIO: tenemos que sus atributos propios son CIF, dirección y estado, el cual el último funciona como un filtro de seguridad para saber si esta habilitado o no como Comercio adherido, ya que con un CIF se puede registrar cualquier comercio, pero hasta que no se coloque como en estado “VALIDADO” no podrá estar activo como un comercio aliado, y esta verificación la hace el Administrador una vez haya chequeado que todos los datos son válidos. Por ultimo el getRol() tiene un return de “COMERCIO”. 

Para BENEFICIARIO: tenemos que sus atributos propios son dni, y nCupones. Inicialmente ese numero de cupones es de 3 por defecto, se supone que hay una cantidad semanal que se les otorga y se guarda alli. Por ultimo el getRol() tiene un return de “BENEFICIARIO”. 

Para ADMINISTRADOR: tenemos que no tiene como tal atributos propios pero su rol es importante. Por ultimo el getRol() tiene un return de “ADMINISTRADOR”. 

Por otro lado, tenemos dos clases mas: Reserva y Pack. 

En pack, iniciamos dándole atributos propios = un numero de id, único por paquete. Luego contadorId, que como ya vimos en otras clases es static, es decir, se comporta de igual manera para todos los objetos de la clase, y se incrementa cada vez que hay un pack nuevo. También definimos un objeto comercio, porque obviamente cada pack tiene que tener la información respectiva del comercio que la esta ofreciendo. Y ya luego tiene atributos un poco mas informativo sobre lo que contiene el pack como tal su descripción, los alergenos y la franja horaria en la que puede ser recogida. También tiene un atributo Stock almacena la cantidad de packs que hay disponibles. 

Por otro lado, tenemos Reserva la cual tiene un código identificador de la reserva, también tiene un objeto llamado pack para poder tener la información del comercio y sobre el pack al que esta relacionada, tiene un atributo de código de recogida que es el que utilizara el cliente para poder retirar el pack. Y también un objeto Beneficiario donde se tiene la información de quien lo retira. Tiene "EstadoReserva" que indica el estado de la misma. 

Por ultimo, mencionar que hemos definido 2 ENUM: Son listas cerradas de opciones fijas, las cuales en nuestro caso son: EstadoReserva y EstadoComercio. Estas Nos ayudan a definir si el estado de la reserva esta "COMPLETADO", "PENDIENTE", "CANCELADO" O "CONFIRMADO" y de el comercio esta "VALIDADO", "PENDIENTE" O "RECHAZADO"  

Eso por la parte del paquete modelo. 

