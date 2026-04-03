/**
 */
package fr.se301b.taskset;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Task Set</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.se301b.taskset.TaskSet#getSchedulingPolicy <em>Scheduling Policy</em>}</li>
 *   <li>{@link fr.se301b.taskset.TaskSet#getOwnedTasks <em>Owned Tasks</em>}</li>
 *   <li>{@link fr.se301b.taskset.TaskSet#getOwnedConnections <em>Owned Connections</em>}</li>
 * </ul>
 *
 * @see fr.se301b.taskset.TasksetPackage#getTaskSet()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='UniqueTaskNames'"
 * @generated
 */
public interface TaskSet extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Scheduling Policy</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.se301b.taskset.SchedulingPolicy}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Scheduling Policy</em>' attribute.
	 * @see fr.se301b.taskset.SchedulingPolicy
	 * @see #setSchedulingPolicy(SchedulingPolicy)
	 * @see fr.se301b.taskset.TasksetPackage#getTaskSet_SchedulingPolicy()
	 * @model
	 * @generated
	 */
	SchedulingPolicy getSchedulingPolicy();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.TaskSet#getSchedulingPolicy <em>Scheduling Policy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Scheduling Policy</em>' attribute.
	 * @see fr.se301b.taskset.SchedulingPolicy
	 * @see #getSchedulingPolicy()
	 * @generated
	 */
	void setSchedulingPolicy(SchedulingPolicy value);

	/**
	 * Returns the value of the '<em><b>Owned Tasks</b></em>' containment reference list.
	 * The list contents are of type {@link fr.se301b.taskset.Task}.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Task#getTaskSet <em>Task Set</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Owned Tasks</em>' containment reference list.
	 * @see fr.se301b.taskset.TasksetPackage#getTaskSet_OwnedTasks()
	 * @see fr.se301b.taskset.Task#getTaskSet
	 * @model opposite="taskSet" containment="true"
	 * @generated
	 */
	EList<Task> getOwnedTasks();

	/**
	 * Returns the value of the '<em><b>Owned Connections</b></em>' containment reference list.
	 * The list contents are of type {@link fr.se301b.taskset.Connection}.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Connection#getTaskSet <em>Task Set</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Owned Connections</em>' containment reference list.
	 * @see fr.se301b.taskset.TasksetPackage#getTaskSet_OwnedConnections()
	 * @see fr.se301b.taskset.Connection#getTaskSet
	 * @model opposite="taskSet" containment="true"
	 * @generated
	 */
	EList<Connection> getOwnedConnections();

} // TaskSet
