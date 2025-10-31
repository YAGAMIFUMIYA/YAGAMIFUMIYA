package com.example.webapplicationtodo.controller;

import com.example.webapplicationtodo.helper.ToDoHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.webapplicationtodo.service.ToDoService;
import com.example.webapplicationtodo.entity.ToDo;
import com.example.webapplicationtodo.form.ToDoForm;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

//ToDo：コントローラー
@Controller
@RequestMapping("/todos")
@RequiredArgsConstructor
public class ToDoController {
//    DI
    private final ToDoService toDoService;
//    「すること」の一覧を表示します
    @GetMapping
    public String list(Model model){
        model.addAttribute("todos", toDoService.findAllToDo());
        return "todo/list";
    }
//     指定されたIDの「すること」の詳細を表示します
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model,
                         RedirectAttributes attributes){
//        することにIDに対応する「すること」情報を取得
        ToDo ToDo = toDoService.findByIdToDo(id);
        if (ToDo != null){
//            対象データがある場合にはモデルに格納
            model.addAttribute("todo", toDoService.findByIdToDo(id));
            return "todo/detail";
        }else{
//            対象データがない場合はフラッシュメッセージを設定
            attributes.addFlashAttribute("errorMessage", "対象データがありません。");
            return "redirect:/todos";
        }
    }
//    -------登録・更新処理追加-------
//    新規登録画面を表示します
    @GetMapping("/form")
    public String newToDo(@ModelAttribute ToDoForm form){
//        新規登録画面の設定
        form.setIsNew(true);
        return "todo/form";
    }
//    新規登録を実行します
    @PostMapping("/save")
    public String create(@Validated ToDoForm form,
                             BindingResult bindingResult,
                             RedirectAttributes attributes){
//        -----バリデーションチェック-----
//        入力チェックNG：入力画面を表示する
        if(bindingResult.hasErrors()){
//            新規登録画面の設定
            form.setIsNew(true);
            return "todo/form";
        }
//        エンティティへの変換
        ToDo ToDo = ToDoHelper.convertToDo(form);
//        登録の実行
        toDoService.insertToDo(ToDo);
//        フラッシュメッセージの設定
        attributes.addFlashAttribute("message","新しいToDoが作成されました。");
        return "redirect:/todos";
    }
//    指定されたIDの修正画面を表示します。
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model,
                       RedirectAttributes attributes){
//        IDに対応する「すること」を取得
        ToDo target = toDoService.findByIdToDo(id);
        if(target != null){
//        対象データがある場合はFormへの変換
        ToDoForm form = ToDoHelper.convertToDoForm(target);
//        モデルに格納
        model.addAttribute("toDoForm",form);
        return "todo/form";
    }else{
//        対象データがない場合はフラッシュメッセージを設定
            attributes.addFlashAttribute("errorMessage","対象データがありません");
//            一覧画面へリダイレクト
            return "redirect:/todos";
        }
    }

//    することの情報を更新します
    @PostMapping("/update")
    public String update(@Validated ToDoForm form,
                         BindingResult bindingResult,
                         RedirectAttributes attributes){
//        -----バリデーションチェック-----
//        入力チェックNG：入力画面を表示する
        if(bindingResult.hasErrors()){
//            更新画面の設定
            form.setIsNew(false);
            return "todo/form";
        }
//        エンティティへの変換
        ToDo ToDo = ToDoHelper.convertToDo(form);
//        更新の実行
        toDoService.updateToDo(ToDo);
//        フラッシュメッセージの設定
        attributes.addFlashAttribute("message","ToDoが更新されました。");
        return "redirect:/todos";
    }
//    指定されたIDの「すること」を削除します
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id,
                         RedirectAttributes attributes){
//        削除の実行
        toDoService.deleteToDo(id);
//        フラッシュメッセージの設定
        attributes.addFlashAttribute("message","ToDoが削除されました。");
        return "redirect:/todos";
    }
}
