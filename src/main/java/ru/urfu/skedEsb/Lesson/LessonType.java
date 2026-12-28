package ru.urfu.skedEsb.Lesson;

import com.fasterxml.jackson.annotation.JsonValue;

public enum LessonType {

    // Для повторяющихся кодов к имени константы добавлен id из справочника.
    SEMI(1, "SEMI", "практические занятия"),
    LECT(2, "LECT", "лекции"),
    LAB(3, "LAB", "лабораторные занятия"),
    MID_CHECK(4, "MID_CHECK", "экзамен"),
    CONS(5, "CONS", "консультация перед экзаменом"),
    MID_CHECK_6(6, "MID_CHECK", "зачет дифференцированный"),
    EVENT_OTHER(7, "EVENT_OTHER", "курсовой проект"),
    MID_CHECK_8(8, "MID_CHECK", "зачет"),
    CONS_9(9, "CONS", "консультации (практические занятия)"),
    CONS_10(10, "CONS", "консультации (лекции)"),
    CONS_11(11, "CONS", "консультации (лабораторные занятия)"),
    CUR_CHECK(12, "CUR_CHECK", "курсовая работа"),
    MID_CHECK_22(22, "MID_CHECK", "экзамен накопительный/письменный экзамен"),
    MID_CHECK_23(23, "MID_CHECK", "интегрированный экзамен"),
    EVENT_OTHER_24(24, "EVENT_OTHER", "проект по модулю"),
    EVENT_OTHER_26(26, "EVENT_OTHER", "междисциплинарный курсовой проект"),
    CONS_27(27, "CONS", "консультация перед госэкзаменом"),
    MID_CHECK_28(28, "MID_CHECK", "выпускная квалификационная работа"),
    MID_CHECK_29(29, "MID_CHECK", "государственный экзамен"),
    EVENT_OTHER_30(30, "EVENT_OTHER", "производственная практика"),
    EVENT_OTHER_31(31, "EVENT_OTHER", "учебная практика"),
    EVENT_OTHER_32(32, "EVENT_OTHER", "факультативные занятия"),
    LECT_33(33, "LECT", "обзорные лекции"),
    EVENT_OTHER_34(34, "EVENT_OTHER", "нормоконтроль"),
    MID_CHECK_35(35, "MID_CHECK", "независимый тестовый контроль"),
    EVENT_OTHER_36(36, "EVENT_OTHER", "1-я производственная практика"),
    CONS_38(38, "CONS", "консультирование и контроль (ЭО)"),
    CONS_39(39, "CONS", "консультации"),
    CONS_40(40, "CONS", "консультации (зачет)"),
    CONS_41(41, "CONS", "консультация перед зачетом"),
    EVENT_OTHER_45(45, "EVENT_OTHER", "защита курсового проекта"),
    EVENT_OTHER_46(46, "EVENT_OTHER", "защита курсовой работы"),
    EVENT_OTHER_47(47, "EVENT_OTHER", "Зачет-Проект по модулю"),
    EVENT_OTHER_48(48, "EVENT_OTHER", "расчетно-графическая работа"),
    SELF(49, "SELF", "домашняя работа"),
    EVENT_OTHER_50(50, "EVENT_OTHER", "программный продукт"),
    CUR_CHECK_51(51, "CUR_CHECK", "контрольная работа"),
    CUR_CHECK_52(52, "CUR_CHECK", "реферат"),
    EVENT_OTHER_53(53, "EVENT_OTHER", "проектный продукт"),
    CUR_CHECK_54(54, "CUR_CHECK", "эссе"),
    EVENT_OTHER_55(55, "EVENT_OTHER", "графические работы"),
    SEMI_56(56, "SEMI", "коллоквиум"),
    EVENT_OTHER_57(57, "EVENT_OTHER", "исследовательская работа"),
    EVENT_OTHER_58(58, "EVENT_OTHER", "отчет по лабораторным работам"),
    EVENT_OTHER_59(59, "EVENT_OTHER", "Научные доклады"),
    CUR_CHECK_60(60, "CUR_CHECK", "конспект литературных источников"),
    EVENT_OTHER_61(61, "EVENT_OTHER", "перевод иностранного текста"),
    EVENT_OTHER_62(62, "EVENT_OTHER", "Педагогическая практика"),
    EVENT_OTHER_63(63, "EVENT_OTHER", "Внеучебные мероприятия"),
    CONS_64(64, "CONS", "Консультирование ВКР"),
    EVENT_OTHER_65(65, "EVENT_OTHER", "защита практики"),
    EVENT_OTHER_66(66, "EVENT_OTHER", "тезисы"),
    EVENT_OTHER_67(67, "EVENT_OTHER", "Исследовательские работы"),
    EVENT_OTHER_68(68, "EVENT_OTHER", "Технологическая практика"),
    EVENT_OTHER_69(69, "EVENT_OTHER", "предзащита"),
    EVENT_OTHER_70(70, "EVENT_OTHER", "онлайн"),
    EVENT_OTHER_71(71, "EVENT_OTHER", "Научные мероприятия"),
    EVENT_OTHER_72(72, "EVENT_OTHER", "Прочие мероприятия"),
    EVENT_OTHER_73(73, "EVENT_OTHER", "Студенческие мероприятия"),
    EVENT_OTHER_74(74, "EVENT_OTHER", "Студенческое мероприятие"),
    EVENT_OTHER_75(75, "EVENT_OTHER", "расчетная работа"),
    EVENT_OTHER_76(76, "EVENT_OTHER", "Итоговое тестирование");

    private int id;
    private String modeusTitle;
    private String title;

    LessonType(int id, String modeusTitle, String title) {
        this.id = id;
        this.modeusTitle = modeusTitle;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getModeusTitle() {
        return modeusTitle;
    }

    @JsonValue
    public String getTitle() {
        return title;
    }

    public static LessonType byId(int id) {
        for (LessonType type : values()) {
            if (type.id == id) {
                return type;
            }
        }
        throw new IllegalArgumentException("Неизвестный тип занятия с id " + id);
    }
}
