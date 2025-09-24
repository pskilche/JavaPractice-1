package com.kilches.generalpractice;

class TestEmployee {

    private int id;
    private String name;

    public TestEmployee(){

    }
    public TestEmployee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean equals(Object o) {
        if(o == null || !(o instanceof TestEmployee)) {
            return false;
        }

        if(this == o) {
            return true;
        }
        TestEmployee e2 = (TestEmployee) o;
        if(this.getId() == e2.getId() && this.getName().equals(e2.getName())) {
            return true;
        } else {
            return
                    false;
        }
    }

    public int hashCode(){
        return getId();
    }
}