package br.com.aws.SpringBootAws.repository;

import br.com.aws.SpringBootAws.model.Usuario;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.IgnoreNullsMode;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepository {
    private final DynamoDbTable<Usuario> table;

    public UsuarioRepository(DynamoDbEnhancedClient client){
        this.table = client.table("Usuarios", TableSchema.fromBean(Usuario.class));
    }

    public Usuario save(Usuario user){
        table.putItem(user);
        return user;
    }

    public Optional<Usuario> findById(String id){
        return Optional.ofNullable(table.getItem(Key.builder().partitionValue(id).build()));
    }

    public List<Usuario> findAll(){
        return table.scan().items().stream().toList();
    }

    public Usuario update(Usuario user){
        table.updateItem(b -> b.item(user)
                .ignoreNullsMode(IgnoreNullsMode.SCALAR_ONLY));
        return user;
    }
    public void delete(String id){
        table.deleteItem(Key.builder().partitionValue(id).build());
    }
}
