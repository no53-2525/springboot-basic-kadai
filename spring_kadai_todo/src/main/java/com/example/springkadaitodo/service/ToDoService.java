package com.example.springkadaitodo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.repository.ToDoRepository;

@Service
public class ToDoService {
	private final ToDoRepository todoRepository;
	//依存性の注入（DI）を行う（コンストラクタインジェクション）
	public ToDoService(ToDoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}
	
	//新規タイトルの登録メソッド
	//public void createToDo(String todosTitle, String todosPriority, String todosStatus ) {
		//if (todosTitle == null || todosTitle.isEmpty()) {
			//throw new IllegalArgumentException("タイトル名を入力してください。");
	//	}
	//タイトルの重複✓
		//if (!todoRepository.findByTitle(todosTitle).isEmpty()) {
		//	throw new IllegalArgumentException("そのタイトルは入力済です。");
		//}
		
	//タイトル登録用のエンティティを作成
		//ToDo todo = new ToDo();
		//todo.setTodosTitle(todosTitle);
		//todo.setTodosPriority(todosPriority);
		//todo.setTodosStatus(todosStatus);
		
	//ToDoの登録
		//todoRepository.save(todo);
	//}
	//Todoの一括取得メソッド
		public List<ToDo> getAllTodos(){
			return todoRepository.findAll();
		}

}
