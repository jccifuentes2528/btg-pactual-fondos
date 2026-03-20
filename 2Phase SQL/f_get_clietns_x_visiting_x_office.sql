--** Autor : juan Cifuentes 
--** obj   : clientes con productos en sucursales que visitan

-- Consulta solicitada:
-- Obtener los nombres de los clientes que tienen inscrito algún producto disponible solo en las sucursales que visitan.

SELECT DISTINCT 
    c.id,
    c.nombre,
    c.apellidos
FROM cliente c
INNER JOIN inscripcion i  ON i.idCliente  = c.id
INNER JOIN producto   p   ON p.id         = i.idProducto
WHERE EXISTS (
    -- El cliente ha visitado al menos una sucursal que tiene el producto
    SELECT 1
    FROM disponibilidad d
    INNER JOIN visitan v ON v.idSucursal = d.idSucursal
    WHERE d.idProducto = p.id
      AND v.idCliente  = c.id
)
AND NOT EXISTS (
    -- Pero hay al menos una sucursal que tiene el producto y el cliente NO ha visitado
    SELECT 1
    FROM disponibilidad d
    WHERE d.idProducto = p.id
      AND d.idSucursal NOT IN (
          SELECT v.idSucursal 
          FROM visitan v 
          WHERE v.idCliente = c.id
      )
);