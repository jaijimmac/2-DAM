use('accesoDatos');
db.createCollection("Prueba");

db.Prueba.insertOne({
  student_id: 654321,
  products: [
    {
      type: "exam",
      score: 90,
    },
    {
      type: "homework",
      score: 88,
    }
  ],
  class_id: 550,
});

db.Prueba.insertMany([
  {
    student_id: 546789,
    products: [
      {
        type: "quiz",
        score: 50,
      }
          ],
    class_id: 551,
  },
  {
    student_id: 777777,
    products: [
      {
        type: "quiz",
        score: 67,
      }
    ],
    class_id: 550,
  }  
])


