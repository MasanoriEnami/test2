package com.example.webapp.helper;

import com.example.webapp.entity.ToDo;
import com.example.webapp.form.ToDoForm;

/** 
 * ToDo:ヘルパー
 */
public class ToDoHelper {
	/** 
	 * ToDoへの変換
	 */
	public static ToDo convertToDo(ToDoForm form) {
		ToDo todo = new ToDo();
		todo.setId(form.getId());
		todo.setTodo(form.getTodo());
		todo.setDetail(form.getDetail());
		return todo;
		
	}
	
	/** 
	 * ToDoFormへの変換
	 */
	public static ToDoForm convertToDoForm(ToDo todo) {
		ToDoForm from = new ToDoForm();
		from.setId(todo.getId());
		from.setTodo(todo.getTodo());
		from.setDetail(todo.getDetail());
		// 更新画面設定
		from.setIsNew(false);
		return from;
	}
}
