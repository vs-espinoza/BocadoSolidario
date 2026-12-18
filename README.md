Hemos creado la familia de usuarios, la cual funciona como herencia, tenemos un usuario(clase madre) la cual es pública y abstracta, esto significa que no podríamos crear un objeto directamente desde esta clase: Colocamos de esta manera para declararla: 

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

Para BENEFICIARIO: tenemos que sus atributos propios son dni, y nCupones.

Para ADMINISTRADOR: tenemos que no tiene como tal atributos propios pero su rol es importante. 

