package br.cesul.studentregistry.repository;

import br.cesul.studentregistry.model.Student;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;

// Serve para fazer atualizações no mongo (set)
import static com.mongodb.client.model.Updates.set;

public class StudentRepository {
    private final MongoCollection<Student> col;

    public StudentRepository(MongoDatabase db) {
        // Delega para o outro construtor
        this(db, "students");
    }

    public StudentRepository(MongoDatabase db, String colName) {
        // Se quiser uma coleção TIPADA (Student) usar Student.class. O pojocoded faz o mapeamento
        this.col = db.getCollection(colName, Student.class);
    }

    // findAll - Retorna todos os estudantes
    public List<Student> findAll(){
        var list = new ArrayList<Student>();
        col.find().into(list); // find retorna um iteravel (outro tipo de dado) e preenchemos com into a lista
        return list;
    }

    // Salva um estudante e retorna
    public Student save (Student s){
        col.insertOne(s);
        return s;
    }

    private Bson byId(String id){
        return Filters.or(Filters.eq("_id", id), Filters.eq("id", id));
    }

    public void toggleFlag(String id){
        // Encontrar o student com base no id
        // Atualizar o isActive dele para O CONTRARIO do atual
        var found = col.find(byId(id)).first();
        if(found != null){
            col.updateOne(byId(id), set("active", !found.isActive())); // Inverte o valor
        }
    }

    public void updateField(String id, double newGrade){
        col.updateOne(byId(id), set("grade", newGrade));
        // set = { grade : newGrade }
    }

    public void deleteAll(){
        col.deleteMany(new Document());
        // ou col.drop();
    }
}
